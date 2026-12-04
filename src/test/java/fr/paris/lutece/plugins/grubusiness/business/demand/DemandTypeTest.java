/*
 * Copyright (c) 2002-2025, City of Paris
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
package fr.paris.lutece.plugins.grubusiness.business.demand;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

/**
 * DemandType must survive a Java serialization: a JCache configured store-by-value (Lutece 8 cache, Hazelcast) copies
 * the cached values that way.
 */
public class DemandTypeTest
{
    @Test
    public void testListOfDemandTypesSurvivesSerialization( ) throws IOException, ClassNotFoundException
    {
        DemandType demandType = new DemandType( );
        demandType.setId( 7 );
        demandType.setIdDemandType( "DT-7" );
        demandType.setLabel( "Type 7" );
        demandType.addMetaData( DemandType.DEMANDTYPE_METADATA_PUSH, DemandType.DEMANDTYPE_METADATA_PUSH_DISABLE );
        demandType.addMetaData( DemandType.DEMANDTYPE_METADATA_DEFAULT_SUBJECT, "Sujet" );
        List<DemandType> list = new ArrayList<>( );
        list.add( demandType );

        ByteArrayOutputStream bytes = new ByteArrayOutputStream( );
        try ( ObjectOutputStream out = new ObjectOutputStream( bytes ) )
        {
            out.writeObject( list );
        }
        Object copy;
        try ( ObjectInputStream in = new ObjectInputStream( new ByteArrayInputStream( bytes.toByteArray( ) ) ) )
        {
            copy = in.readObject( );
        }

        DemandType read = ( (List<?>) copy ).stream( ).map( DemandType.class::cast ).findFirst( ).orElseThrow( );
        assertEquals( 7, read.getId( ) );
        assertEquals( "DT-7", read.getIdDemandType( ) );
        assertEquals( "Type 7", read.getLabel( ) );
        assertTrue( read.isPushDisabled( ) );
        assertEquals( "Sujet", read.getDefaultSubject( ) );
    }

    @Test
    public void testPushIsEnabledWithoutMetaData( )
    {
        assertFalse( new DemandType( ).isPushDisabled( ) );
    }
}
