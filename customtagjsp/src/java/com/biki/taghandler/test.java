
package com.biki.taghandler;
import jakarta.servlet.jsp.JspException;
import jakarta.servlet.jsp.JspWriter;
import jakarta.servlet.jsp.tagext.TagSupport;

public class test extends TagSupport
{

    @Override
    public int doStartTag() throws JspException
    {
        //write any  business logic here or backend code provide here
        try 
        {
                 JspWriter out=pageContext.getOut();
        
                int a=1000,b=203,c;
                c=a+b;
          
                out.write("sum is "+c);
                     
        } 
        catch (Exception e) 
        {
            System.out.println(e);
        }
   
       return SKIP_BODY;
    }
    
    
    
}
