%{
	#include<stdio.h>
    #include<stdlib.h>
    int isEven(int number){
        if(number%2==0){
            return 1;
        }
        return 0;
    }
%}

%%
[0-9]+ {
    int num = atoi(yytext);
    if(isEven(num)){
        printf("The number is even!\n");
    }else{
        printf("The number is odd!\n");
    }
}
\n {return 0;}
. {/* do nothing! */}
%%

int main(){
	printf("Enter the stream (Ctrl + D to exit) : \n");
	yylex();
	return 0;
}

int yywrap(){
	return 1;
}