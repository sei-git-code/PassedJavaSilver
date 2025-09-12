erDiagram

users ||--o{ answers : "has"
users ||--o{ user_logs : "writes"

questions ||--o{ choices : "has"
questions ||--o{ answers : "answered by"
questions ||--o{ question_tags : ""
tags ||--o{ question_tags : ""

answers ||--o{ answer_choices : ""
choices ||--o{ answer_choices : ""

users {
bigint id PK
varchar email
varchar password_hash
varchar display_name
timestamptz created_at
}

questions {
bigint id PK
text content
text explanation
varchar type -- single / multiple
timestamptz created_at
}

choices {
bigint id PK
bigint question_id FK
text content
boolean is_correct
integer sort_order
}

tags {
bigint id PK
varchar name
}

question_tags {
bigint question_id FK
bigint tag_id FK
}

answers {
bigint id PK
bigint user_id FK
bigint question_id FK
timestamptz answered_at
boolean is_correct
integer score
}

answer_choices {
bigint id PK
bigint answer_id FK
bigint choice_id FK
boolean is_selected
}

user_logs {
bigint id PK
bigint user_id FK
varchar action
jsonb detail
timestamptz created_at
}
