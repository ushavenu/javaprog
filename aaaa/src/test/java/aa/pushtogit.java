package aa;

public class pushtogit {

	// Online Java Compiler
	// Use this editor to write, compile and run your Java code online
	    
	    public static void main(String[] args) {
	        int a[][]={{1,0,1},{1,1,1},{1,1,0}};
	        int row=a.length;
	        int col=a[0].length;
	        boolean rows[]=new boolean[row];
	        boolean cols[]=new boolean[col];
	        for(int i=0;i<row;i++)
	        {
	            for(int j=0;j<col;j++)
	            {
	                System.out.print(a[i][j]+" ");
	                
	                if(a[i][j]==0)
	                {
	                    rows[i]=true;
	                    cols[j]=true;
	                }
	            }
	System.out.println();
	        }
	        
	        for(int i=0;i<row;i++ )
	        {
	            for(int j=0;j<col;j++)
	            {
	                if(rows[i]||cols[j])
	                {
	                    a[i][j]=0;
	                }
	            }
	        }
	        System.out.println("***********************");
	        for(int i=0;i<row;i++)
	        {
	            for(int j=0;j<col;j++)
	            {
	                System.out.print(a[i][j]);
	            }
	            System.out.println("");
	        }
	    }
	}

	    


