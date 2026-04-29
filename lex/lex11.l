%{
	#include<stdio.h>
%}

%%
^[a-zA-Z_][a-zA-Z0-9_]*$ {printf("Yes the string is a valid identifier!\n");}
" " {return 0;}
\n {return 0;}
.+ {printf("Not a valid identifier!\n");}
%%

int main(){
	printf("Enter the stream (Ctrl + D to exit) : \n");
	yylex();
	return 0;
}

int yywrap(){
	return 1;
}