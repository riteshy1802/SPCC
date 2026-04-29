%{
	#include<stdio.h>
%}

%%
[0-9]+ {printf("The number %s is an integer\n", yytext);}
[0-9]+\.[0-9]+ {printf("The number %s is a fp number\n", yytext);}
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