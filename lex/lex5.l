%{
	#include<stdio.h>
%}

%%
[0-9] {printf("Digit : %s\n", yytext);}
[a-zA-Z] {printf("Alphabet : %s\n", yytext);}
[ \t\n] {/* ignore this */}
. {printf("Unknown : %s\n", yytext);}
%%

int main(){
	printf("Enter the stream (Ctrl + D to exit) : ");
	yylex();
	return 0;
}

int yywrap(){
	return 1;
}