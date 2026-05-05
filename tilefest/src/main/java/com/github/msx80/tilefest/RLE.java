package com.github.msx80.tilefest;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

public class RLE {

    public static byte[] encode(byte[] input) {
        try(ByteArrayOutputStream baos = new ByteArrayOutputStream(input.length))
        {
	        int count;
	
	        for (int i = 0; i < input.length; i++) {
	            count = 1;
	            while (i + 1 < input.length && input[i] == input[i + 1] && count < 127) {
	                count++;
	                i++;
	            }
	            baos.write(input[i]);
	            baos.write((byte)count);
	        }
	
	        return baos.toByteArray();
        } catch (IOException e) {
			throw new RuntimeException(e);
		}
    }

    public static byte[] decode(byte[] encoded) {
    	try(ByteArrayOutputStream baos = new ByteArrayOutputStream(encoded.length))
        {

	        for (int i = 0; i < encoded.length; i += 2) {
	            byte value = encoded[i];
	            byte count = encoded[i + 1];
	
	            for (int j = 0; j < count; j++) {
	                baos.write(value); // Fill the decoded array with the byte value
	            }
	        }
	
	        return baos.toByteArray();
        }catch (IOException e) {
			throw new RuntimeException(e);
		}
    }

}