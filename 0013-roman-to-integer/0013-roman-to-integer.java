class Solution {
    public int romanToInt(String s){
    int n=0;
    int l= s.length();
    for(int i=0; i<l; i++){
        char ch= s.charAt(i);
        if(i+1<l && ch=='I' && s.charAt(i+1)=='V'){
            n+=4;
            i+=1;
        }
        else if(i+1<l && ch=='I' && s.charAt(i+1)=='X'){
            n+=9;
            i+=1;
        }
        else if(i+1<l && ch=='X' && s.charAt(i+1)=='L'){
            n+=40;
            i+=1;
        }
        else if(i+1<l && ch=='X' && s.charAt(i+1)=='C'){
            n+=90;
            i+=1;
        }
        else if(i+1<l && ch=='C' && s.charAt(i+1)=='D'){
            n+=400;
            i+=1;
        }
        else if(i+1<l && ch=='C' && s.charAt(i+1)=='M'){
            n+=900;
            i+=1;
        }
        else if(ch=='I'){
            n+=1;
        }
        else if(ch=='V'){
            n+=5;
        }
        else if(ch=='X'){
            n+=10;
        }
        else if(ch=='L'){
            n+=50;
        }
        else if(ch=='C'){
            n+=100;
        }
        else if(ch=='M'){
            n+=1000;
        }
        else if(ch=='D'){
            n+=500;
        }
    }
    return n;
    }
}