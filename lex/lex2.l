%{
	#include<stdio.h>
%}

%%
[a-zA-Z]+ {printf("The String %s is a word\n", yytext);}
[0-9]+ {printf("The String %s is a number\n", yytext);}
[ \t\n] {/* ignore this! */}
. {printf("The string is neither a word nor a number : %s\n", yytext);}
%%

int main(){
	printf("Enter the stream (Ctrl + D to exit) : ");
	yylex();
	return 0;
}

int yywrap(){
	return 1;
}