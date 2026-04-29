%{
	#include<stdio.h>
%}

%%
[ \t\n] {/* ignore it */}
"char"|"float"|"int"|"double"|"if"|"else"|"while"|"for" {printf("Keyword : %s\n", yytext);}
[0-9]+ {printf("Number : %s\n", yytext);}
[a-zA-Z_][a-zA-Z_0-9]* {printf("Identifier : %s\n", yytext);}
[+\-/*=] {printf("Operator : %s\n", yytext);}
[(){},;] {printf("Special symbols : %s\n", yytext);}
. {printf("Ignoring this : %s\n", yytext);}
%%

int main(){
	printf("Enter the stream (Ctrl + D to exit) : ");
	yylex();
	return 0;
}

int yywrap(){
	return 1;
}