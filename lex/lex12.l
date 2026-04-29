%{
	#include<stdio.h>
%}

%%
"char"|"float"|"int"|"double"|"if"|"else"|"for"|"while" {printf("Keyword : %s\n", yytext);}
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