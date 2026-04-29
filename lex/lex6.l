%{
	#include<stdio.h>
    int vowels=0;
%}

%%
[aeiouAEIOU] {vowels++;}
[ \t\n] {/* ignore this */}
. {printf("Unknown : %s\n", yytext);}
%%

int main(){
	printf("Enter the stream (Ctrl + D to exit) : ");
	yylex();
    printf("The number of vowels in string are : %d\n", vowels);
	return 0;
}

int yywrap(){
	return 1;
}