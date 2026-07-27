## Annotations

1. `@MappedSuperClass` - Parent of all entities
2. `@Id` - Primary Key
3. `@GeneratedValue` - Auto Generate a value
4. `@CreatedDate / @LastModifiedDate` - Auto-generates tima stamps
5. `@Entity` - tells JPA that this class is the table 
6. `@Table` - modify table metadata
7. `@OneToMany /@ManytoOne / / @ManyToMany` - Establish relationship between entities
8. `@Enumerated` - tells hibernate that this field is enum
9. `@ElementCollection` - tells hibernate that this is a collection of non entities or simple values like an enum