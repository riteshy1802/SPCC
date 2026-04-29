%{
    #include<stdio.h>
    int digits = 0;
    int alphabets = 0;
    int special = 0;    
%}

%%
[$%^&()#@!] {special++;}
[0-9] {digits++;}
[a-zA-Z] {alphabets++;}
[^a-zA-Z0-9 \t] { special++; }
\n {return 0;}
. {/*Ignore this shit!*/}
%%

int main(){
    printf("Enter the stream (Ctrl + D to exit) : ");
    yylex();
    printf("The number of digits : %d\n", digits);
    printf("The number of alphabets : %d\n", alphabets);
    printf("The number of specials : %d\n", special);
    return 0;
}

int yywrap(){
    return 1;
}