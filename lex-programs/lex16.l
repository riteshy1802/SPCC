%{
    #include<stdio.h>
    #include <stdlib.h>
    int checkEvenOrOdd(int number){
        if(number%2==0){
            return 1;
        }else{
            return 0;
        }
    }
%}

%%
[0-9]+ {
    int num = atoi(yytext);
    if(checkEvenOrOdd(num)){
        printf("The number %d is an even number!\n", num);
    }else{
        printf("The number %d is an odd number!\n", num);
    }
}
%%

int main(){
    printf("Enter the stream (Ctrl + D) to exit : ");
    yylex();
    return 0;
}

int yywrap(){
    return 1;
}