package logic.unit;

public class FlyingUnit extends BaseUnit{

    public FlyingUnit(int startColum, int startRow, boolean isWhite, String name){
        super(startColum, startRow,isWhite, name);
        this.setHp(2);
        this.setFlying(true);
    }

    public boolean move(int direction){
        if(direction < 0 || direction > 3){
            return false;
        }

        int nextRow = getRow();
        int nextCol = getColumn();

        if(direction == 0){
            nextRow += 2;
        } else if(direction == 1){
            nextCol += 2;
        } else if(direction == 2){
            nextRow -= 2;
        } else if(direction == 3){
            nextCol -= 2;
        }

        if(nextRow < 0 || nextRow > 4 || nextCol < 0 || nextCol > 4){
            return false;
        }

        setRow(nextRow);
        setColumn(nextCol);
        return true;
    }
}
