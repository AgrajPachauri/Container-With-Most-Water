import java.util.Scanner;
import java.io.*;
import java.lang.*;
class Container_with_most_water 
{
    public int maxArea(int[] height)
    {
        
        int i=0;
        int j=height.length-1;
        int ans,area=0;
        while(i<j)
        {
            int w=j-i;
            ans=w*Math.min(height[i],height[j]);
            area=Math.max(area,ans);
            if(height[i]<height[j])
            {
                i++;
            }
            else
            {
                j--;
            }
        }
        return area;
    }
}
