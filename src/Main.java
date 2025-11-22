
void main() {
    Locale.setDefault(Locale.US);
    Scanner sc = new Scanner(System.in);

    System.out.println("Digite a quantidade de numeros que voce deseja armazenar: ");
    int N = sc.nextInt();
    double [] vet = new double[N];
    double maior = vet[0];
    int posicaoMaior = 0;

    for (int i = 0; i<N; i++){
        System.out.println("Digite um numero: ");
        vet[i] = sc.nextDouble();
    }

    for (int i=1; i<N; i++){
        if (vet[i] > maior){
            maior = vet[i];
            posicaoMaior = i;
        }
    }

    System.out.printf("O maior valor armazenado e %.2f, e a posicao do maior valor armazenado e %d%n", maior, posicaoMaior);

    sc.close();
}
