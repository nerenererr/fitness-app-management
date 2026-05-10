# 🏋️ Fitness App — Gym & Member Manager

A Java application to manage gyms and members for a fitness company, built with **Jakarta Persistence (JPA)** and **ObjectDB**.

---

## 📁 Project Structure

```
src/
├── dao/
│   ├── GymDAO.java
│   └── MemberDAO.java
├── models/
│   ├── Gym.java
│   └── Member.java
└── Main.java
META-INF/
└── persistence.xml
```

---

## 🛠️ Technologies

| Technology | Purpose |
|---|---|
| Java | Main language |
| Jakarta Persistence (JPA) | ORM / database mapping |
| ObjectDB | Object database |

---

## 🗂️ Data Model

### Gym
| Field | Type | Description |
|---|---|---|
| `id` | `int` | Auto-generated, not in constructor |
| `name` | `String` | Gym name |
| `city` | `String` | City |
| `monthlyFee` | `double` | Monthly membership fee |
| `members` | `List<Member>` | Enrolled members (inverse side) |

### Member
| Field | Type | Description |
|---|---|---|
| `id` | `int` | Auto-generated, not in constructor |
| `fullName` | `String` | Full name |
| `age` | `int` | Age |
| `vip` | `boolean` | VIP status |
| `gyms` | `List<Gym>` | Enrolled gyms (owner side) |

> The `Member` entity owns the `@ManyToMany` relationship via the `MEMBER_GYM` join table.

---

## ⚙️ GymDAO Operations

| Method | Description |
|---|---|
| `insertGym(Gym)` | Insert a new gym |
| `updateGym(int, Gym)` | Update any field except ID |
| `deleteGym(int)` | Delete a gym by ID |
| `getMembersByGym(int)` | Get all members of a gym |
| `getMembersCount()` | Member count per gym |
| `getGymsWithLessTenMembers()` | Gyms with fewer than 10 members |
| `getTop5HighestFeeGyms()` | Top 5 most expensive gyms |
| `getCheapestGymByCity(String)` | Cheapest gym in a given city |

---

## ⚙️ MemberDAO Operations

| Method | Description |
|---|---|
| `insertMember(Member)` | Insert a new member |
| `updateMember(int, Member)` | Update any field except ID |
| `deleteMember(int)` | Delete a member by ID |
| `assignMember(int, int)` | Assign a member to a gym |
| `removeMemberFromGym(int, int)` | Remove a member from a gym |
| `getGymsByMemberId(int)` | Get all gyms a member is enrolled in |
| `getAverageMemberAge()` | Average age of all members |
| `getMembersWithoutGym()` | Members not enrolled in any gym |

---

## ▶️ Running the App

1. Make sure `fitnessApp.odb` is accessible or will be created in the working directory.
2. Run `Main.java` — seed data is inserted automatically on the first run.
3. Re-running `Main` is safe; queries will return consistent results.

---

## 📝 Notes

- `deleteMember` and `deleteGym` clean up the join table before removal to avoid orphan records.
- Both sides of the `@ManyToMany` are always kept in sync manually (`assignMember`, `removeMemberFromGym`).
- `Gym` uses `mappedBy = "gyms"` since `Member` is the owning side of the relationship.
