%{
    #include<stdio.h>
    int floatCounts = 0;
    int intCounts = 0;
%}

%%
[0-9]+\.[0-9]+ {floatCounts++; /* remember to escape the decimal */}
[0-9]+ {intCounts++;}
[ \t\n]+ {/* ignore this */}
. {/* ignore this as well */}
%%  

int main(){
    printf("Enter the stream (Ctrl + D) to exit : ");
    yylex();
    printf("The number of floats are %d\n", floatCounts);
    printf("The number of ints are : %d\n", intCounts);
    return 0;
}

int yywrap(){
    return 1;
}