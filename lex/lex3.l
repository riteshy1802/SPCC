%{
	#include<stdio.h>
    int lines=0;
    int words=0;
    int chars=0;
%}

%%
\n {lines++; chars++;}
[ \t]+ {chars+=yyleng;}
[^ \t\n]+ {chars+=yyleng; words++;}
%%

int main(){
	printf("Enter the stream (Ctrl + D to exit) : ");
	yylex();
	printf("\nThe number of lines are : %d", lines);
	printf("\nThe number of words are : %d", words);
	printf("\nThe number of chars are : %d", chars);
	return 0;
}

int yywrap(){
	return 1;
}