import com.google.gson.*;
import java.util.ArrayList;


public class NoobChain {
	
	public static ArrayList<Block> blockchain = new ArrayList<Block>();
	public static int difficulty = 5; // must have five zeros infront

	public static void main(String[] args) {	
		//add our blocks to the blockchain ArrayList:
		
		blockchain.add(new Block("Hi im the first block", "0"));
		System.out.println("Trying to Mine block 1... ");
		blockchain.get(0).mineBlock(difficulty);
		
		blockchain.add(new Block("Yo im the second block",blockchain.get(blockchain.size()-1).hash));
		System.out.println("Trying to Mine block 2... ");
		blockchain.get(1).mineBlock(difficulty);
		
		blockchain.add(new Block("Hey im the third block",blockchain.get(blockchain.size()-1).hash));
		System.out.println("Trying to Mine block 3... ");
		blockchain.get(2).mineBlock(difficulty);	
		
		System.out.println("\nBlockchain is Valid: " + isChainValid());
		
		String blockchainJson = new GsonBuilder().setPrettyPrinting().create().toJson(blockchain);
		System.out.println("\nThe block chain: ");
		System.out.println(blockchainJson);
	}
	
	public static Boolean isChainValid() {
		Block currentBlock; 
		Block previousBlock;
		String hashTarget = new String(new char[difficulty]).replace('\0', '0');
		
		//loop through blockchain to check hashes:
		for(int i=1; i < blockchain.size(); i++) {
			currentBlock = blockchain.get(i);
			previousBlock = blockchain.get(i-1);
			//compare registered hash and calculated hash:
			if(!currentBlock.hash.equals(currentBlock.calculateHash()) ){
				System.out.println("Current Hashes not equal");			
				return false;
			}
			//compare previous hash and registered previous hash
			if(!previousBlock.hash.equals(currentBlock.previousHash) ) {
				System.out.println("Previous Hashes not equal");
				return false;
			}
			//check if hash is solved
			if(!currentBlock.hash.substring( 0, difficulty).equals(hashTarget)) {
				System.out.println("This block hasn't been mined");
				return false;
			}
		}
		return true;
	}
}
//protection: proof-of-work -> have to find the exact combination to get the hash (a no once)
/*The Goal: Your code set a difficulty = 5. This means a valid hash must start with five leading zeros (00000...).

The Process: For each block, your miner (the mineBlock method) did the following:

It took the block's data (e.g., "Hi im the first block").

It took the previousHash (for the first block, this is "0").

It took the timeStamp.

It started a counter called the nonce at 0.

It combined all this data into a string and calculated its SHA-256 hash.

It checked: Does this hash start with "00000"?

No. It then incremented the nonce to 1 and tried again. Then 2, then 3... all the way up to...

Yes! It found a hash that starts with 00000! The mining loop stops.

The Result: The "Block Mined!!!" message prints, along with the winning hash.

Block 1 Hash: 0000059184a... ✅ (Starts with 00000)

Block 2 Hash: 00000df793e... ✅ (Starts with 00000)

Block 3 Hash: 000004c5ac5... ✅ (Starts with 00000)

NONCE-> HOW MANY GUESSES IT TOOK TO GET THE VALUE (five zeros infront)*/