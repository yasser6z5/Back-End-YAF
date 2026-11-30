/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entities;

import jakarta.json.bind.annotation.JsonbTransient;
import jakarta.persistence.Basic;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlTransient;
import java.io.Serializable;
import java.util.Date;
import java.util.List;

/**
 *
 * @author Godsfavor
 */
@Entity
@Table(name = "matches")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "Matches.findAll", query = "SELECT m FROM Matches m"),
    @NamedQuery(name = "Matches.findByMatchId", query = "SELECT m FROM Matches m WHERE m.matchId = :matchId"),
    @NamedQuery(name = "Matches.findByMatchday", query = "SELECT m FROM Matches m WHERE m.matchday = :matchday"),
    @NamedQuery(name = "Matches.findByMatchDate", query = "SELECT m FROM Matches m WHERE m.matchDate = :matchDate"),
    @NamedQuery(name = "Matches.findByHomeGoals", query = "SELECT m FROM Matches m WHERE m.homeGoals = :homeGoals"),
    @NamedQuery(name = "Matches.findByAwayGoals", query = "SELECT m FROM Matches m WHERE m.awayGoals = :awayGoals")})
public class Matches implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "match_id")
    private Integer matchId;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "matchday")
    private String matchday;
    @Basic(optional = false)
    @NotNull
    @Column(name = "match_date")
    @Temporal(TemporalType.TIMESTAMP)
    private Date matchDate;
    @Column(name = "home_goals")
    private Integer homeGoals;
    @Column(name = "away_goals")
    private Integer awayGoals;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "matches", fetch = FetchType.EAGER)
    private List<MatchPlayers> matchPlayersList;
    @JoinColumn(name = "home_team_id", referencedColumnName = "team_id")
    @ManyToOne(optional = false, fetch = FetchType.EAGER)
    private Teams homeTeamId;
    @JoinColumn(name = "away_team_id", referencedColumnName = "team_id")
    @ManyToOne(optional = false, fetch = FetchType.EAGER)
    private Teams awayTeamId;

    public Matches() {
    }

    public Matches(Integer matchId) {
        this.matchId = matchId;
    }

    public Matches(Integer matchId, String matchday, Date matchDate) {
        this.matchId = matchId;
        this.matchday = matchday;
        this.matchDate = matchDate;
    }

    public Integer getMatchId() {
        return matchId;
    }

    public void setMatchId(Integer matchId) {
        this.matchId = matchId;
    }

    public String getMatchday() {
        return matchday;
    }

    public void setMatchday(String matchday) {
        this.matchday = matchday;
    }

    public Date getMatchDate() {
        return matchDate;
    }

    public void setMatchDate(Date matchDate) {
        this.matchDate = matchDate;
    }

    public Integer getHomeGoals() {
        return homeGoals;
    }

    public void setHomeGoals(Integer homeGoals) {
        this.homeGoals = homeGoals;
    }

    public Integer getAwayGoals() {
        return awayGoals;
    }

    public void setAwayGoals(Integer awayGoals) {
        this.awayGoals = awayGoals;
    }

    @XmlTransient
     @JsonbTransient
    public List<MatchPlayers> getMatchPlayersList() {
        return matchPlayersList;
    }

    public void setMatchPlayersList(List<MatchPlayers> matchPlayersList) {
        this.matchPlayersList = matchPlayersList;
    }

    public Teams getHomeTeamId() {
        return homeTeamId;
    }

    public void setHomeTeamId(Teams homeTeamId) {
        this.homeTeamId = homeTeamId;
    }

    public Teams getAwayTeamId() {
        return awayTeamId;
    }

    public void setAwayTeamId(Teams awayTeamId) {
        this.awayTeamId = awayTeamId;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (matchId != null ? matchId.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Matches)) {
            return false;
        }
        Matches other = (Matches) object;
        if ((this.matchId == null && other.matchId != null) || (this.matchId != null && !this.matchId.equals(other.matchId))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entities.Matches[ matchId=" + matchId + " ]";
    }
    
}
