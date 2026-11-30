/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entities;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
import jakarta.xml.bind.annotation.XmlRootElement;
import java.io.Serializable;

/**
 *
 * @author Godsfavor
 */
@Entity
@Table(name = "match_players")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "MatchPlayers.findAll", query = "SELECT m FROM MatchPlayers m"),
    @NamedQuery(name = "MatchPlayers.findByMatchId", query = "SELECT m FROM MatchPlayers m WHERE m.matchPlayersPK.matchId = :matchId"),
    @NamedQuery(name = "MatchPlayers.findByPlayerId", query = "SELECT m FROM MatchPlayers m WHERE m.matchPlayersPK.playerId = :playerId"),
    @NamedQuery(name = "MatchPlayers.findByIsStarter", query = "SELECT m FROM MatchPlayers m WHERE m.isStarter = :isStarter")})
public class MatchPlayers implements Serializable {

    private static final long serialVersionUID = 1L;
    @EmbeddedId
    protected MatchPlayersPK matchPlayersPK;
    @Column(name = "is_starter")
    private Boolean isStarter;
    @JoinColumn(name = "match_id", referencedColumnName = "match_id", insertable = false, updatable = false)
    @ManyToOne(optional = false, fetch = FetchType.EAGER)
    private Matches matches;
    @JoinColumn(name = "player_id", referencedColumnName = "player_id", insertable = false, updatable = false)
    @ManyToOne(optional = false, fetch = FetchType.EAGER)
    private Players players;

    public MatchPlayers() {
    }

    public MatchPlayers(MatchPlayersPK matchPlayersPK) {
        this.matchPlayersPK = matchPlayersPK;
    }

    public MatchPlayers(int matchId, int playerId) {
        this.matchPlayersPK = new MatchPlayersPK(matchId, playerId);
    }

    public MatchPlayersPK getMatchPlayersPK() {
        return matchPlayersPK;
    }

    public void setMatchPlayersPK(MatchPlayersPK matchPlayersPK) {
        this.matchPlayersPK = matchPlayersPK;
    }

    public Boolean getIsStarter() {
        return isStarter;
    }

    public void setIsStarter(Boolean isStarter) {
        this.isStarter = isStarter;
    }

    public Matches getMatches() {
        return matches;
    }

    public void setMatches(Matches matches) {
        this.matches = matches;
    }

    public Players getPlayers() {
        return players;
    }

    public void setPlayers(Players players) {
        this.players = players;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (matchPlayersPK != null ? matchPlayersPK.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof MatchPlayers)) {
            return false;
        }
        MatchPlayers other = (MatchPlayers) object;
        if ((this.matchPlayersPK == null && other.matchPlayersPK != null) || (this.matchPlayersPK != null && !this.matchPlayersPK.equals(other.matchPlayersPK))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entities.MatchPlayers[ matchPlayersPK=" + matchPlayersPK + " ]";
    }
    
}
