public class MovieRater {
    public static void main(String[] args){
        Movie m1 = new Movie("Interstellar", "Someone goes int to space", 95);
        Movie m2 = new Movie("Hunger Game", "Kids are sent to a game where they have to kill each other", 80);
        Movie m3 = new Movie("Spider-Man", "High school student became a spider",89);
        Movie m4 = new Movie("Odyyseus", "A man goes on a journey to get home", 75);
        Movie m5 = new Movie("Inception","Stealing dreams",5);

        Movie[] movies = {m1, m2, m3, m4, m5};

        Movie m;
        public static void sortMovies(Movie[] arr){}
            for(int i = 0; i < arr.length; i++){
                m = arr[i];
                int mIndex = i;
                for(int j = i+1; j < arr.length; j++){
                    if(arr[i].compareTo(m) < 0){
                        mIndex = j;
                        m = arr[j];
                    }
            }

        }

        public int compareTo(Movie other){
            if(this.getRating() != other.getRating(){
                return this.getRating() - other.getRating();
            }else{
                return this.getName().compareTo(other.getName());
            }
        }
    }
}
