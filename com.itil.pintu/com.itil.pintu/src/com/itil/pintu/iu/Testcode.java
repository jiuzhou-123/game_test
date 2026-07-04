package com.itil.pintu.iu;

import java.util.Random;

public class Testcode {
    public static String code(int n){
        Random r=new Random();
        String code="";
        for(int i=0;i<n;i++){
            int a=r.nextInt(3);
            switch(a){
                case 0://数字
                    code+=r.nextInt(10);
                    break;
                    case 1://字母小写
                        code+=(char)('a'+r.nextInt(26));
                        break;
                        case 2:
                            code+=(char)('A'+r.nextInt(26));
                            break;
            }
        }
        return code;
    }
}
