%{
    #include<stdio.h>
    int lines = 1;
    int words = 0;
    int chars = 0;
%}

%%

\n {lines++; chars++;}
[ \t]+ {chars+=yyleng;}
[^ \t\n]+ {words++; chars+=yyleng;}

%%

int main(){
    printf("Enter the stream (Ctrl + D to stop) : ");
    yylex();
    printf("\nThe number of lines are : %d", lines);
    printf("\nThe number of words are : %d", words);
    printf("\nThe number of chars are : %d", chars);
}

int yywrap(){
    return 1;
}