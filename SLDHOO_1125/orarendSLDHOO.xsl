<?xml version="1.0" encoding="UTF-8"?>
<stylesheet xmlns:xsl="http://www.w3.org/1999/XSL/Transform" version="2.0">
    <html>
        <head>
            <style>
                th {background-color: lightgreen}
            </style>
        </head>
        <body>
            <h1>SLDHOO órarend</h1>
            <table border = "4">
                <tr>
                    <th>ID</th>
                    <th>Tantárgy</th>
                    <th>Típus</th>
                    <th>Nap</th>
                    <th>Kezdés</th>
                    <th>Befejezés</th>
                    <th>Helyszín</th>
                    <th>Oktató</th>
                    <th>Szak</th>
                </tr>

                <xsl:for-each select="orarend/ora">
                    <tr>
                        <td><xsl:value-of select="@id"/></td>
                        <td><xsl:value-of select="@tipus"/></td>
                        <td><xsl:value-of select="targy"/></td>
                        <td><xsl:value-of select="idopont/nap"/></td>
                        <td><xsl:value-of select="idopont/tol"/>:00</td>
                        <td><xsl:value-of select="idopont/ig"/>:30</td>
                        <td><xsl:value-of select="helyszin"/></td>
                        <td><xsl:value-of select="oktato"/></td>
                        <td><xsl:value-of select="szak"/></td>
                    </tr>
                </xsl:for-each>
            </table>
        </body>
    </html>
</stylesheet>