%{
	#include<stdio.h>
    int spaces=0;
    int tabs=0;
%}

%%
\t {tabs++;}
" " {spaces++;}
\n {return 0;}
. {/* ignore this! */}
%%

int main(){
	printf("Enter the stream (Ctrl + D to exit) : ");
	yylex();
    printf("The number of spaces in the sentence is : %d\n", spaces);
    printf("The number of tabs in the sentence is : %d\n", tabs);
	return 0;
}

int yywrap(){
	return 1;
}