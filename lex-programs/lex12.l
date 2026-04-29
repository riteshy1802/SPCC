%{
    #include<stdio.h>
%}

%%
"char"|"float"|"int"|"if"|"else"|"while"|"for"|"return" {printf("Keyword : %s\n", yytext);}
[ \t\n]+ {/*Ignore this shit!*/}
.  { /* ignore others */ }
%%

int main(){
    printf("Enter the stream (Ctrl + D to exit)  : ");
    yylex();
    return 0;
}

int yywrap(){
    return 1;
}
