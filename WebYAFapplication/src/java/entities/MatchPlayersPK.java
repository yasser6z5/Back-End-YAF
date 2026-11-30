/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entities;

import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.validation.constraints.NotNull;
import java.io.Serializable;

/**
 *
 * @author Godsfavor
 */
@Embeddable
public class MatchPlayersPK implements Serializable {

    @Basic(optional = false)
    @NotNull
    @Column(name = "match_id")
    private int matchId;
    @Basic(optional = false)
    @NotNull
    @Column(name = "player_id")
    private int playerId;

    public MatchPlayersPK() {
    }

    public MatchPlayersPK(int matchId, int playerId) {
        this.matchId = matchId;
        this.playerId = playerId;
    }

    public int getMatchId() {
        return matchId;
    }

    public void setMatchId(int matchId) {
        this.matchId = matchId;
    }

    public int getPlayerId() {
        return playerId;
    }

    public void setPlayerId(int playerId) {
        this.playerId = playerId;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (int) matchId;
        hash += (int) playerId;
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof MatchPlayersPK)) {
            return false;
        }
        MatchPlayersPK other = (MatchPlayersPK) object;
        if (this.matchId != other.matchId) {
            return false;
        }
        if (this.playerId != other.playerId) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entities.MatchPlayersPK[ matchId=" + matchId + ", playerId=" + playerId + " ]";
    }
    
}
