package models;
import enums.SeatType;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Seat extends BaseModel {

    private Integer rowNo;
    private Integer columnNo;
    private SeatType seatType;
}