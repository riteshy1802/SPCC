%{
	#include<stdio.h>
    #include<ctype.h>
%}

%%
[a-z] {printf("Uppercased version of %c is %c\n", yytext[0], toupper(yytext[0]));}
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