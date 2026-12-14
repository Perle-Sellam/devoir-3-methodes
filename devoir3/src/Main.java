void main()
{
    // Chaque ligne représente un participant et chaque colonne une épreuve.
    // Nous avons donc 5 participants et 3 épreuves
    double[][] notes =
            {
                    {12, 14, 16}, // indice 0 : participant n°1
                    {8, 12, 15},  // indice 1 : participant n°2
                    {18, 17, 19}, // indice 2 : participant n°3
                    {4, 18, 17},  // indice 3 : participant n°4
                    {15, 15, 15}  // indice 4 : participant n°5
            };

    System.out.println("PARTICIPANTS QUALIFIES");
    double[][] note;
    int participants;
    double moyenne;
    boolean trouve =true;

    calculerMoyenne(notes,participants);
    estQualifié(notes, participants);

    System.out.println("Participant" + [i]+"- Moyenne" + moyenne);

    // À vous de jouer


    System.out.println();
    System.out.println("CLASSEMENT");
    echangerParticipant(double[][] notes, int participant1, int participant2);
    afficherClassement(double[][] notes);



    // À vous de jouer

}
// À vous de jouer ici pour définir les fonctions et / ou les procédures
public static double calculerMoyenne(double[][] notes, int participant)
{
   double moyenne;
   double note1;
   double note2;
   double note3;
   for(int i = 0 ; i < notes.length; i++)
   {
       moyenne= notes.length[0] + notes.length[1] + notes.length[2] /3;
   }


   return moyenne;
}

public static boolean estQualifié(double[][] notes, int participant)
{
    boolean trouve = true;
    for (int i=0; i < notes.length; i++)
        if (notes[i] < 5 )
        {
            trouve = false;
        }

    return trouve;
}

public static void echangerParticipant(double[][] notes, int participant1, int participant2 )
{
    int participant1;
    int participant2;
    int participant3;
    int participant4;
    int participant5;
    double temp;

    for(int i = 0; i < notes.length; i++)
    {
        notes.length[0] = participant1;
        notes.length[1] = participant2;
        notes.length[2] = participant3;
        notes.length[3] = participant4;
        notes.length[4] = participant5;
    }while()
}

public static void afficherClassement(double[][] notes)
{
    double moyenneP1;
    double moyenneP2;
    double temp = moyenne;

    for(int i = 0; i < notes.length; i++ )
    {
        if (moyenneP1 < moyenneP2)
        {
            temp = moyenneP2;
        }
    }while()

}