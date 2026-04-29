%{
	#include<stdio.h>
    int special=0;
    int digits=0;
    int alphabet=0;
%}

%%
[0-9] {digits++;}
[a-zA-Z] {alphabet++;}
[$%^&()@!#] {special++;}
[^ a-zA-Z0-9 \t] {special++;}
\n {return 0;}
. {/* ignore this! */}
%%

int main(){
	printf("Enter the stream (Ctrl + D to exit) : ");
	yylex();
    printf("The number of special symbols are : %d\n", special);
    printf("The number of digits are : %d\n", digits);
    printf("The number of alphabets are : %d\n", alphabet);
	return 0;
}

int yywrap(){
	return 1;
}