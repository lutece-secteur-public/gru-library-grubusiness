/*
 * Copyright (c) 2002-2026, City of Paris
 * All rights reserved.
 *
 * Redistribution and use in source and binary forms, with or without
 * modification, are permitted provided that the following conditions
 * are met:
 *
 *  1. Redistributions of source code must retain the above copyright notice
 *     and the following disclaimer.
 *
 *  2. Redistributions in binary form must reproduce the above copyright notice
 *     and the following disclaimer in the documentation and/or other materials
 *     provided with the distribution.
 *
 *  3. Neither the name of 'Mairie de Paris' nor 'Lutece' nor the names of its
 *     contributors may be used to endorse or promote products derived from
 *     this software without specific prior written permission.
 *
 * THIS SOFTWARE IS PROVIDED BY THE COPYRIGHT HOLDERS AND CONTRIBUTORS "AS IS"
 * AND ANY EXPRESS OR IMPLIED WARRANTIES, INCLUDING, BUT NOT LIMITED TO, THE
 * IMPLIED WARRANTIES OF MERCHANTABILITY AND FITNESS FOR A PARTICULAR PURPOSE
 * ARE DISCLAIMED. IN NO EVENT SHALL THE COPYRIGHT HOLDERS OR CONTRIBUTORS BE
 * LIABLE FOR ANY DIRECT, INDIRECT, INCIDENTAL, SPECIAL, EXEMPLARY, OR
 * CONSEQUENTIAL DAMAGES (INCLUDING, BUT NOT LIMITED TO, PROCUREMENT OF
 * SUBSTITUTE GOODS OR SERVICES; LOSS OF USE, DATA, OR PROFITS; OR BUSINESS
 * INTERRUPTION) HOWEVER CAUSED AND ON ANY THEORY OF LIABILITY, WHETHER IN
 * CONTRACT, STRICT LIABILITY, OR TORT (INCLUDING NEGLIGENCE OR OTHERWISE)
 * ARISING IN ANY WAY OUT OF THE USE OF THIS SOFTWARE, EVEN IF ADVISED OF THE
 * POSSIBILITY OF SUCH DAMAGE.
 *
 * License 1.0
 */
package fr.paris.lutece.plugins.grubusiness.business.web.rs;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

import org.junit.jupiter.api.Test;

/**
 * Tests of the generic status enumeration
 */
public class EnumGenericStatusTest
{
    private static final String BUNDLE_PATH = "/fr/paris/lutece/plugins/grubusiness/resources/grubusiness_messages";
    private static final String KEY_PREFIX = "grubusiness.";

    @Test
    public void testConfirmedStatus( )
    {
        assertTrue( EnumGenericStatus.exists( 16 ) );
        assertEquals( EnumGenericStatus.CONFIRMED, EnumGenericStatus.getByStatusId( 16 ) );
        assertFalse( EnumGenericStatus.CONFIRMED.isFinalStatus( ) );
    }

    @Test
    public void testEveryStatusHasALabel( ) throws IOException
    {
        // Each file is read on its own: a ResourceBundle would fall back on the default file
        for ( String strFile : new String [ ] {
                BUNDLE_PATH + ".properties", BUNDLE_PATH + "_fr.properties"
        } )
        {
            Properties labels = new Properties( );

            try ( InputStream in = getClass( ).getResourceAsStream( strFile ) )
            {
                assertNotNull( in, "Missing file " + strFile );
                labels.load( in );
            }

            for ( EnumGenericStatus status : EnumGenericStatus.values( ) )
            {
                String strKey = status.getLabel( ).substring( KEY_PREFIX.length( ) );
                assertTrue( labels.containsKey( strKey ), "Missing label " + strKey + " in " + strFile );
            }
        }
    }
}
