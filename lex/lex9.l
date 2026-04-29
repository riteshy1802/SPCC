%{
	#include<stdio.h>
%}

%%
[$%^&()@!#] {printf("Special symbol found : %s\n", yytext);}
\n {return 0;}
. {/* ignore this! */}
%%

int main(){
	printf("Enter the stream (Ctrl + D to exit) : ");
	yylex();
	return 0;
}

int yywrap(){
	return 1;
}