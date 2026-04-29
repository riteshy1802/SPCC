%{
	#include<stdio.h>
%}

%%
[aeiouAEIOU] {printf("The character %s is a vowel\n", yytext);}
[a-zA-Z] {printf("The character %s is a consonant\n", yytext);}
\n {return 0;}
. {printf("Invalid input %s\n", yytext);}
%%

int main(){
	printf("Enter the stream (Ctrl + D to exit) : ");
	yylex();
	return 0;
}

int yywrap(){
	return 1;
}