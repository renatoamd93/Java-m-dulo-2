
import java.util.*;

public class ListaExercicios {
    public static void main(String[] args) {
        //ex1a();
        //ex10Brasil();
    }

    static void ex1a() {
        for(int i=1;i<=100;i++) System.out.print(i+" ");
    }

    static void ex1b() {
        for(int i=100;i>=1;i--) System.out.print(i+" ");
    }

    static void ex1c() {
        for(int i=0;i<=100;i+=2) System.out.print(i+" ");
    }

    static void ex1d() {
        for(int i=0;i<100;i+=3) System.out.print(i+" ");
    }

    static void ex1e() {
        for(int i=0;i<=100;i++) if(i%2==0) System.out.print(i+" ");
    }

    static void ex1f() {
        for(int i=0;i<=1000;i++) if(i%4==0) System.out.print(i+" ");
    }

    static void ex2a() {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++) arr[i]=sc.nextInt();
        int soma=0;
        for(int x:arr) soma+=x;
        System.out.println(soma);
    }

    static void ex2b() {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++) arr[i]=sc.nextInt();
        int maior=arr[0], menor=arr[0];
        for(int x:arr){ if(x>maior) maior=x; if(x<menor) menor=x;}
        System.out.println(maior+" "+menor);
    }

    static void ex2c() {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++) arr[i]=sc.nextInt();
        double soma=0;
        for(int x:arr) soma+=x;
        System.out.println(soma/n);
    }

    static void ex2d() {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++) arr[i]=sc.nextInt();
        Arrays.sort(arr);
        double med;
        if(n%2==0) med=(arr[n/2-1]+arr[n/2])/2.0;
        else med=arr[n/2];
        System.out.println(med);
    }

    static void ex2e() {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++) arr[i]=sc.nextInt();
        Map<Integer,Integer> freq=new HashMap<>();
        for(int x:arr) freq.put(x,freq.getOrDefault(x,0)+1);
        int moda=arr[0],max=0;
        for(int x:freq.keySet()) if(freq.get(x)>max){max=freq.get(x); moda=x;}
        System.out.println(moda);
    }

    static void ex3() {
        Scanner sc=new Scanner(System.in);
        String s=sc.next();
        char[] c=s.toCharArray();
        boolean pal=true;
        for(int i=0;i<c.length/2;i++) if(c[i]!=c[c.length-1-i]) pal=false;
        System.out.println(pal?"Sim":"Não");
    }

    static void ex4() {
        Scanner sc=new Scanner(System.in);
        double salMin=sc.nextDouble();
        int dep=sc.nextInt();
        double sal=sc.nextDouble();
        double taxa=sc.nextDouble();
        double imposto=0;
        if(sal>12*salMin) imposto=0.2*sal;
        else if(sal>5*salMin) imposto=0.08*sal;
        imposto+=imposto*0.04;
        imposto-=(dep*0.02*imposto);
        imposto-=taxa;
        System.out.println(imposto);
    }

    static void ex5() {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        String[] nomes=new String[n];
        for(int i=0;i<n;i++) nomes[i]=sc.next();
        for(String nome:nomes){
            for(char c:nome.toCharArray()){
                if("aeiouAEIOU".indexOf(c)>=0) System.out.println(c+" vogal");
                else System.out.println(c+" consoante");
            }
        }
    }

    static void ex6() {
        Scanner sc=new Scanner(System.in);
        double massa=sc.nextDouble();
        int tempo=0;
        while(massa>=0.5){
            massa/=2;
            tempo+=50;
        }
        int h=tempo/3600; int m=(tempo%3600)/60; int s=tempo%60;
        System.out.println(massa+" "+h+":"+m+":"+s);
    }

    static void ex7() {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] v1=new int[n],v2=new int[n],v3=new int[n];
        for(int i=0;i<n;i++) v1[i]=sc.nextInt();
        for(int i=0;i<n;i++) v2[i]=sc.nextInt();
        for(int i=0;i<n;i++) v3[i]=sc.nextInt();
        int soma1=Arrays.stream(v1).sum();
        int soma2=Arrays.stream(v2).sum();
        int soma3=Arrays.stream(v3).sum();
        int prod1=1,prod2=1,prod3=1;
        for(int x:v1) prod1*=x;
        for(int x:v2) prod2*=x;
        for(int x:v3) prod3*=x;
        double media1=soma1/(double)n,media2=soma2/(double)n,media3=soma3/(double)n;
        int[] somas={soma1,soma2,soma3};
        int[] prods={prod1,prod2,prod3};
        double[] medias={media1,media2,media3};
        int somaTotal=Arrays.stream(somas).sum();
        int prodTotal=1; for(int x:prods) prodTotal*=x;
        double mediaTotal=Arrays.stream(medias).average().getAsDouble();
        System.out.println(somaTotal+" "+prodTotal+" "+mediaTotal);
    }

    static void ex8() {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        String[] nomes=new String[n];
        for(int i=0;i<n;i++) nomes[i]=sc.next();
        int[] votos=new int[n];
        int qtd=sc.nextInt();
        for(int i=0;i<qtd;i++){
            int v=sc.nextInt();
            if(v>=0 && v<n) votos[v]++;
        }
        int max=0,idx=0;
        for(int i=0;i<n;i++) if(votos[i]>max){max=votos[i]; idx=i;}
        System.out.println(nomes[idx]+" "+max);
    }

    static void ex9() {
        Scanner sc=new Scanner(System.in);
        int n=0;
        String[] prod=new String[100];
        int[] qtd=new int[100];
        while(true){
            int op=sc.nextInt();
            if(op==1){prod[n]=sc.next(); qtd[n]=sc.nextInt(); n++;}
            else if(op==2){String nome=sc.next(); for(int i=0;i<n;i++) if(prod[i].equals(nome)) System.out.println(qtd[i]);}
            else if(op==3){String nome=sc.next(); int val=sc.nextInt(); for(int i=0;i<n;i++) if(prod[i].equals(nome)) qtd[i]+=val;}
            else if(op==0) break;
        }
    }

    static void desenhar(int n,char c){
        for(int i=0;i<n;i++) System.out.print(c);
    }

    static void ex10Brasil() {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        for(int i=0;i<n;i++){
            desenhar(n,'*');
            System.out.println();
        }
    }

    static void ex10Alemanha() {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        for(int i=0;i<n/3;i++){desenhar(n,'*');System.out.println();}
        for(int i=0;i<n/3;i++){desenhar(n,'&');System.out.println();}
        for(int i=0;i<n/3;i++){desenhar(n,'%');System.out.println();}
    }

    static void ex10Argentina() {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        for(int i=0;i<n;i++){
            if(i<n/3||i>=2*n/3) desenhar(n,'*');
            else desenhar(n,'&');
            System.out.println();
        }
    }

    static void ex10Belgica() {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(j<n/3) System.out.print('*');
                else if(j<2*n/3) System.out.print('&');
                else System.out.print('%');
            }
            System.out.println();
        }
    }

    static void ex10Inglaterra() {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(i==j||i+j==n-1) System.out.print('*');
                else System.out.print('&');
            }
            System.out.println();
        }
    }

    static void ex10Coreia() {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(i<n/2) System.out.print('*');
                else System.out.print('&');
            }
            System.out.println();
        }
    }

    static void ex10USA() {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(i<n/2 && j<n/2) System.out.print('*');
                else if(i%2==0) System.out.print('&');
                else System.out.print('%');
            }
            System.out.println();
        }
    }

    static void ex10Catar() {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(j<n/2) System.out.print('*');
                else System.out.print('&');
            }
            System.out.println();
        }
    }

    static void ex10Japao() {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int centro=n/2;
        int raio=n/4;
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(Math.pow(i-centro,2)+Math.pow(j-centro,2)<=raio*raio) System.out.print('*');
                else System.out.print('&');
            }
            System.out.println();
        }
    }
}
