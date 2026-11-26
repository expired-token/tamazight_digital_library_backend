package model

import (
	"time"

	"github.com/lib/pq"
)

type User struct {
	ID         uint           `json:"id" gorm:"primaryKey"`
	KeycloakId uint           `json:"keycloak_id" gorm:"unique;notnull"`
	Email      string         `json:"email" gorm:"unique;notnull"`
	Username   string         `json:"username" gorm:"unique;notnull"`
	FirstName  string         `json:"firstname"`
	LastName   string         `json:"lastname"`
	Country    string         `json:"country"`
	Languages  pq.StringArray `json:"languages" gorm:"type:text[]"`
	Dialects   pq.StringArray `json:"dialects" gorm:"type:text[]"`
	Badges     pq.StringArray `json:"badges" gorm:"type:text[]"`
	CreatedAt  time.Time      `json:"created_at"`
	UpdatedAt  time.Time      `json:"updated_at"`
}
