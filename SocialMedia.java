// SocialMedia
// __________________________
// - posts : ArrayList<String>
// _______________________________________
// + SocialMedia(filename : String) 1pts
// + postsWithLength(minLength : int) : int 2pt
// + postsWithHashtag(hashtag : String) : ArrayList<String> 2pt
// + main(args : String[]) : void 5pts

import java.util.ArrayList;

public class SocialMedia {

    private ArrayList<String> posts;

    public SocialMedia(String filename) {
        posts = FileReader.getStringData(filename);
    }

    public int postsWithLength(int minLength) {
        int count = 0;
        // for (int i = 0; i < posts.size(); i++) {
        //     if (posts.get(i).length() >= minLength) {
        //         count++;
        //     }
        // }
        for (String post : posts) {
            if (post.length() >= minLength) {
                count++;
            }
        }
        return count;
    }

    public ArrayList<String> postsWithHashtag(String hashtag) {
        ArrayList<String> matches = new ArrayList<String>();
        for (String post : posts) {
            if (post.contains(hashtag)) {
                matches.add(post);
            }
        }
        return matches;
    }

    public static void main(String[] args) {
        // Test with sample1.txt (programming posts)
        System.out.println("=== TESTING SAMPLE1.TXT ===");
        SocialMedia sample1 = new SocialMedia("sample1.txt");

        // Test postsWithLength 50 then 70
        System.out.println("Posts with at least 25 characters: " + sample1.postsWithLength(25));
        System.out.println("Posts with at least 70 characters: " + sample1.postsWithLength(70));

        // Test postsWithHashtag Java
        ArrayList<String> javaPosts = sample1.postsWithHashtag("#Java");
        System.out.println("Posts with #Java: " + javaPosts.size());
        for (String post : javaPosts) {
            System.out.println("  " + post);
        }

        System.out.println();

        // Test with sample2.txt (Marvel posts)
        System.out.println("=== TESTING SAMPLE2.TXT ===");
        SocialMedia sample2 = new SocialMedia("sample2.txt");

        // Test postsWithLength 80
        System.out.println("Posts with at least 80 characters: " + sample2.postsWithLength(80));

        // Test postsWithHashtag Marvel
        ArrayList<String> marvelPosts = sample2.postsWithHashtag("#Marvel");
        System.out.println("Posts with #Marvel: " + marvelPosts.size());
        for (String post : marvelPosts) {
            System.out.println("  " + post);
        }

        // Test postsWithHashtag EndgameHype
        ArrayList<String> endgamePosts = sample2.postsWithHashtag("#EndgameHype");
        System.out.println("Posts with #EndgameHype: " + endgamePosts.size());
        for (String post : endgamePosts) {
            System.out.println("  " + post);
        }
    }
}