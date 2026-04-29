%{
    #include<stdio.h>
%}

%%
^[a-zA-Z_][a-zA-Z0-9]*$ {printf("Found a valid identifier : %s\n", yytext);}
^[^ \t\n]+$ {printf("Invalid Identifier: %s\n", yytext);}
\n { return 0; }
%%

int main(){
    printf("Enter the stream (Ctrl + D to exit) : ");
    yylex();
    return 0;
}

int yywrap(){
    return 1;
}