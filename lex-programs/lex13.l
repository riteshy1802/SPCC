%{
    #include<stdio.h>
    int operators = 0;
    int operands = 0;
%}

%%
[+\-=/*] {operators++;}
[0-9]+ {operands++;}
^[a-zA-Z_][a-zA-Z0-9_]*$ {operands++;}
[ \t\n] {/* ignore this shit !*/}
. {/* also this! */}
%%

int main(){
    printf("Enter the stream (Ctrl + D) to exit : ");
    yylex();
    printf("The number of operators are %d\n", operators);
    printf("The number of operands are : %d\n", operands);
    return 0;
}

int yywrap(){
    return 1;
}