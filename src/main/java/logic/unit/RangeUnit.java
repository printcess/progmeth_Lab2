package logic.unit;

import java.util.ArrayList;

public class RangeUnit extends BaseUnit{
    public RangeUnit(int startColumn, int startRow, boolean isWhite, String name){
        super(startColumn, startRow, isWhite, name);
        setHp(2);
    }

    public void attack(ArrayList<BaseUnit> targetPieces){
        for(BaseUnit target : targetPieces){
            int targetRow;
            if(this.isWhite()){
                targetRow = this.getRow() + 1;
            } else {
                targetRow = this.getRow() - 1;
            }

            if(target.getRow() == targetRow && target.getColumn() == this.getColumn()){
                System.out.println(this.getName() + " attack " + target.getName());
                target.setHp(target.getHp() - this.getPower());
            }

        }
    }
}
