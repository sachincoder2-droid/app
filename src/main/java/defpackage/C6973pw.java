package defpackage;

import java.io.IOException;
import java.net.ProtocolException;

/* JADX INFO: renamed from: pw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C6973pw implements InterfaceC5977mC0 {
    public final boolean a;

    public C6973pw(boolean z) {
        this.a = z;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0172 A[Catch: IOException -> 0x016f, TryCatch #4 {IOException -> 0x016f, blocks: (B:96:0x015a, B:100:0x0162, B:104:0x0180, B:106:0x018e, B:109:0x0197, B:116:0x01ac, B:118:0x01b0, B:122:0x01bd, B:124:0x01d0, B:126:0x01da, B:127:0x01e4, B:111:0x019d, B:103:0x0172), top: B:145:0x015a }] */
    /* JADX WARN: Code duplicated, block: B:106:0x018e A[Catch: IOException -> 0x016f, TryCatch #4 {IOException -> 0x016f, blocks: (B:96:0x015a, B:100:0x0162, B:104:0x0180, B:106:0x018e, B:109:0x0197, B:116:0x01ac, B:118:0x01b0, B:122:0x01bd, B:124:0x01d0, B:126:0x01da, B:127:0x01e4, B:111:0x019d, B:103:0x0172), top: B:145:0x015a }] */
    /* JADX WARN: Code duplicated, block: B:108:0x0196  */
    /* JADX WARN: Code duplicated, block: B:111:0x019d A[Catch: IOException -> 0x016f, TryCatch #4 {IOException -> 0x016f, blocks: (B:96:0x015a, B:100:0x0162, B:104:0x0180, B:106:0x018e, B:109:0x0197, B:116:0x01ac, B:118:0x01b0, B:122:0x01bd, B:124:0x01d0, B:126:0x01da, B:127:0x01e4, B:111:0x019d, B:103:0x0172), top: B:145:0x015a }] */
    /* JADX WARN: Code duplicated, block: B:114:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:116:0x01ac A[Catch: IOException -> 0x016f, TryCatch #4 {IOException -> 0x016f, blocks: (B:96:0x015a, B:100:0x0162, B:104:0x0180, B:106:0x018e, B:109:0x0197, B:116:0x01ac, B:118:0x01b0, B:122:0x01bd, B:124:0x01d0, B:126:0x01da, B:127:0x01e4, B:111:0x019d, B:103:0x0172), top: B:145:0x015a }] */
    /* JADX WARN: Code duplicated, block: B:118:0x01b0 A[Catch: IOException -> 0x016f, TryCatch #4 {IOException -> 0x016f, blocks: (B:96:0x015a, B:100:0x0162, B:104:0x0180, B:106:0x018e, B:109:0x0197, B:116:0x01ac, B:118:0x01b0, B:122:0x01bd, B:124:0x01d0, B:126:0x01da, B:127:0x01e4, B:111:0x019d, B:103:0x0172), top: B:145:0x015a }] */
    /* JADX WARN: Code duplicated, block: B:119:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:122:0x01bd A[Catch: IOException -> 0x016f, TryCatch #4 {IOException -> 0x016f, blocks: (B:96:0x015a, B:100:0x0162, B:104:0x0180, B:106:0x018e, B:109:0x0197, B:116:0x01ac, B:118:0x01b0, B:122:0x01bd, B:124:0x01d0, B:126:0x01da, B:127:0x01e4, B:111:0x019d, B:103:0x0172), top: B:145:0x015a }] */
    /* JADX WARN: Code duplicated, block: B:124:0x01d0 A[Catch: IOException -> 0x016f, TryCatch #4 {IOException -> 0x016f, blocks: (B:96:0x015a, B:100:0x0162, B:104:0x0180, B:106:0x018e, B:109:0x0197, B:116:0x01ac, B:118:0x01b0, B:122:0x01bd, B:124:0x01d0, B:126:0x01da, B:127:0x01e4, B:111:0x019d, B:103:0x0172), top: B:145:0x015a }] */
    /* JADX WARN: Code duplicated, block: B:125:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:130:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:132:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:133:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:135:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:70:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:72:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:74:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:77:0x0104 A[Catch: IOException -> 0x0112, TryCatch #3 {IOException -> 0x0112, blocks: (B:75:0x00fe, B:77:0x0104, B:82:0x0114, B:90:0x0138, B:92:0x013e, B:93:0x0141, B:94:0x0155), top: B:143:0x00fe }] */
    /* JADX WARN: Code duplicated, block: B:79:0x010f A[PHI: r16
  0x010f: PHI (r16v3 FU1) = (r16v2 FU1), (r16v4 FU1) binds: [B:73:0x00fb, B:76:0x0102] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:84:0x012d  */
    /* JADX WARN: Code duplicated, block: B:85:0x012f  */
    /* JADX WARN: Code duplicated, block: B:92:0x013e A[Catch: IOException -> 0x0112, TryCatch #3 {IOException -> 0x0112, blocks: (B:75:0x00fe, B:77:0x0104, B:82:0x0114, B:90:0x0138, B:92:0x013e, B:93:0x0141, B:94:0x0155), top: B:143:0x00fe }] */
    /* JADX WARN: Code duplicated, block: B:98:0x015e  */
    @Override // defpackage.InterfaceC5977mC0
    public final GU1 a(C9488zJ0 c9488zJ0) throws IOException {
        FU1 fu1C;
        boolean z;
        boolean z2;
        IOException iOException;
        FU1 fu1;
        boolean z3;
        GU1 gu1A;
        int i;
        GU1 gu1A2;
        C6026mO1 c6026mO1;
        long jG;
        C6026mO1 c6026mO2;
        Long lValueOf;
        String strD;
        IOException iOException2;
        FU1 fu1C2;
        boolean z4;
        boolean z5;
        Z70 z70 = (Z70) c9488zJ0.h;
        InterfaceC2747a80 interfaceC2747a80 = (InterfaceC2747a80) z70.g;
        InterfaceC2747a80 interfaceC2747a81 = (InterfaceC2747a80) z70.g;
        C8289uq0 c8289uq0 = (C8289uq0) z70.e;
        C5490kO1 c5490kO1 = (C5490kO1) z70.h;
        LT1 lt1 = (LT1) c9488zJ0.i;
        AbstractC5952m63 abstractC5952m63 = lt1.d;
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            try {
                c8289uq0.getClass();
                interfaceC2747a80.a(lt1);
                try {
                    boolean zK = Je3.k(lt1.b);
                    C4420gO1 c4420gO1 = (C4420gO1) z70.d;
                    if (!zK || abstractC5952m63 == null) {
                        z = true;
                        iOException2 = null;
                        c4420gO1.i(z70, true, false, null);
                        fu1C = null;
                    } else {
                        try {
                            if ("100-continue".equalsIgnoreCase(lt1.c.d("Expect"))) {
                                try {
                                    interfaceC2747a81.d();
                                    fu1C2 = z70.c(true);
                                    try {
                                        c8289uq0.getClass();
                                        z4 = false;
                                    } catch (IOException e) {
                                        e = e;
                                        fu1C = fu1C2;
                                        z = true;
                                        if (e instanceof WQ) {
                                            throw e;
                                        }
                                        if (!z70.c) {
                                            throw e;
                                        }
                                        z2 = z;
                                        iOException = e;
                                        if (fu1C != null) {
                                            fu1 = fu1C;
                                            fu1.a = lt1;
                                            fu1.e = c5490kO1.e;
                                            fu1.k = jCurrentTimeMillis;
                                            z3 = z2;
                                            fu1.l = System.currentTimeMillis();
                                            gu1A = fu1.a();
                                            i = gu1A.R;
                                            if (i != 100) {
                                                FU1 fu1C3 = z70.c(false);
                                                if (z3) {
                                                    c8289uq0.getClass();
                                                }
                                                fu1C3.a = lt1;
                                                fu1C3.e = c5490kO1.e;
                                                fu1C3.k = jCurrentTimeMillis;
                                                fu1C3.l = System.currentTimeMillis();
                                                gu1A = fu1C3.a();
                                                i = gu1A.R;
                                            } else {
                                                FU1 fu1C4 = z70.c(false);
                                                if (z3) {
                                                    c8289uq0.getClass();
                                                }
                                                fu1C4.a = lt1;
                                                fu1C4.e = c5490kO1.e;
                                                fu1C4.k = jCurrentTimeMillis;
                                                fu1C4.l = System.currentTimeMillis();
                                                gu1A = fu1C4.a();
                                                i = gu1A.R;
                                            }
                                            c8289uq0.getClass();
                                            if (this.a) {
                                                FU1 fu1D = gu1A.d();
                                                fu1D.g = z70.b(gu1A);
                                                gu1A2 = fu1D.a();
                                            } else {
                                                FU1 fu1D2 = gu1A.d();
                                                fu1D2.g = z70.b(gu1A);
                                                gu1A2 = fu1D2.a();
                                            }
                                            if ("close".equalsIgnoreCase(gu1A2.O.c.d("Connection"))) {
                                                interfaceC2747a81.h().k();
                                            } else {
                                                strD = gu1A2.T.d("Connection");
                                                if (strD == null) {
                                                    strD = null;
                                                }
                                                if ("close".equalsIgnoreCase(strD)) {
                                                    interfaceC2747a81.h().k();
                                                }
                                            }
                                            if (i != 204) {
                                                c6026mO1 = gu1A2.U;
                                                if (c6026mO1 != null) {
                                                    jG = c6026mO1.g();
                                                } else {
                                                    jG = -1;
                                                }
                                                if (jG > 0) {
                                                    StringBuilder sb = new StringBuilder("HTTP ");
                                                    sb.append(i);
                                                    sb.append(" had non-zero Content-Length: ");
                                                    c6026mO2 = gu1A2.U;
                                                    if (c6026mO2 != null) {
                                                        lValueOf = Long.valueOf(c6026mO2.g());
                                                    } else {
                                                        lValueOf = null;
                                                    }
                                                    sb.append(lValueOf);
                                                    throw new ProtocolException(sb.toString());
                                                }
                                            } else {
                                                c6026mO1 = gu1A2.U;
                                                if (c6026mO1 != null) {
                                                    jG = c6026mO1.g();
                                                } else {
                                                    jG = -1;
                                                }
                                                if (jG > 0) {
                                                    StringBuilder sb2 = new StringBuilder("HTTP ");
                                                    sb2.append(i);
                                                    sb2.append(" had non-zero Content-Length: ");
                                                    c6026mO2 = gu1A2.U;
                                                    if (c6026mO2 != null) {
                                                        lValueOf = Long.valueOf(c6026mO2.g());
                                                    } else {
                                                        lValueOf = null;
                                                    }
                                                    sb2.append(lValueOf);
                                                    throw new ProtocolException(sb2.toString());
                                                }
                                            }
                                            return gu1A2;
                                        }
                                        try {
                                            fu1C = z70.c(false);
                                            if (z2) {
                                                c8289uq0.getClass();
                                                fu1 = fu1C;
                                                z2 = false;
                                            } else {
                                                fu1 = fu1C;
                                            }
                                            fu1.a = lt1;
                                            fu1.e = c5490kO1.e;
                                            fu1.k = jCurrentTimeMillis;
                                            z3 = z2;
                                            fu1.l = System.currentTimeMillis();
                                            gu1A = fu1.a();
                                            i = gu1A.R;
                                            if (i != 100) {
                                                FU1 fu1C5 = z70.c(false);
                                                if (z3) {
                                                    c8289uq0.getClass();
                                                }
                                                fu1C5.a = lt1;
                                                fu1C5.e = c5490kO1.e;
                                                fu1C5.k = jCurrentTimeMillis;
                                                fu1C5.l = System.currentTimeMillis();
                                                gu1A = fu1C5.a();
                                                i = gu1A.R;
                                            } else {
                                                FU1 fu1C6 = z70.c(false);
                                                if (z3) {
                                                    c8289uq0.getClass();
                                                }
                                                fu1C6.a = lt1;
                                                fu1C6.e = c5490kO1.e;
                                                fu1C6.k = jCurrentTimeMillis;
                                                fu1C6.l = System.currentTimeMillis();
                                                gu1A = fu1C6.a();
                                                i = gu1A.R;
                                            }
                                            c8289uq0.getClass();
                                            try {
                                                if (this.a) {
                                                    FU1 fu1D3 = gu1A.d();
                                                    fu1D3.g = z70.b(gu1A);
                                                    gu1A2 = fu1D3.a();
                                                } else {
                                                    FU1 fu1D4 = gu1A.d();
                                                    fu1D4.g = z70.b(gu1A);
                                                    gu1A2 = fu1D4.a();
                                                }
                                                if ("close".equalsIgnoreCase(gu1A2.O.c.d("Connection"))) {
                                                    interfaceC2747a81.h().k();
                                                } else {
                                                    strD = gu1A2.T.d("Connection");
                                                    if (strD == null) {
                                                        strD = null;
                                                    }
                                                    if ("close".equalsIgnoreCase(strD)) {
                                                        interfaceC2747a81.h().k();
                                                    }
                                                }
                                                if (i != 204) {
                                                    c6026mO1 = gu1A2.U;
                                                    if (c6026mO1 != null) {
                                                        jG = c6026mO1.g();
                                                    } else {
                                                        jG = -1;
                                                    }
                                                    if (jG > 0) {
                                                        StringBuilder sb3 = new StringBuilder("HTTP ");
                                                        sb3.append(i);
                                                        sb3.append(" had non-zero Content-Length: ");
                                                        c6026mO2 = gu1A2.U;
                                                        if (c6026mO2 != null) {
                                                            lValueOf = Long.valueOf(c6026mO2.g());
                                                        } else {
                                                            lValueOf = null;
                                                        }
                                                        sb3.append(lValueOf);
                                                        throw new ProtocolException(sb3.toString());
                                                    }
                                                } else {
                                                    c6026mO1 = gu1A2.U;
                                                    if (c6026mO1 != null) {
                                                        jG = c6026mO1.g();
                                                    } else {
                                                        jG = -1;
                                                    }
                                                    if (jG > 0) {
                                                        StringBuilder sb4 = new StringBuilder("HTTP ");
                                                        sb4.append(i);
                                                        sb4.append(" had non-zero Content-Length: ");
                                                        c6026mO2 = gu1A2.U;
                                                        if (c6026mO2 != null) {
                                                            lValueOf = Long.valueOf(c6026mO2.g());
                                                        } else {
                                                            lValueOf = null;
                                                        }
                                                        sb4.append(lValueOf);
                                                        throw new ProtocolException(sb4.toString());
                                                    }
                                                }
                                                return gu1A2;
                                            } catch (IOException e2) {
                                                e = e2;
                                            }
                                        } catch (IOException e3) {
                                            e = e3;
                                        }
                                        if (iOException != null) {
                                            throw e;
                                        }
                                        AbstractC4887i73.a(iOException, e);
                                        throw iOException;
                                    }
                                } catch (IOException e4) {
                                    c8289uq0.getClass();
                                    z70.d(e4);
                                    throw e4;
                                }
                            } else {
                                z4 = true;
                                fu1C2 = null;
                            }
                            try {
                                if (fu1C2 == null) {
                                    try {
                                        z70.b = false;
                                        boolean z6 = z4;
                                        try {
                                            long jE = lt1.d.e();
                                            c8289uq0.getClass();
                                            fu1C = fu1C2;
                                            try {
                                                z5 = z6;
                                                C3082bO1 c3082bO1 = new C3082bO1(new X70(z70, interfaceC2747a81.e(lt1, jE), jE));
                                                abstractC5952m63.k(c3082bO1);
                                                c3082bO1.close();
                                            } catch (IOException e5) {
                                                e = e5;
                                                z5 = z6;
                                                z = z5;
                                                if (e instanceof WQ) {
                                                    throw e;
                                                }
                                                if (!z70.c) {
                                                    throw e;
                                                }
                                                z2 = z;
                                                iOException = e;
                                                if (fu1C != null) {
                                                    fu1 = fu1C;
                                                    fu1.a = lt1;
                                                    fu1.e = c5490kO1.e;
                                                    fu1.k = jCurrentTimeMillis;
                                                    z3 = z2;
                                                    fu1.l = System.currentTimeMillis();
                                                    gu1A = fu1.a();
                                                    i = gu1A.R;
                                                    if (i != 100) {
                                                        FU1 fu1C7 = z70.c(false);
                                                        if (z3) {
                                                            c8289uq0.getClass();
                                                        }
                                                        fu1C7.a = lt1;
                                                        fu1C7.e = c5490kO1.e;
                                                        fu1C7.k = jCurrentTimeMillis;
                                                        fu1C7.l = System.currentTimeMillis();
                                                        gu1A = fu1C7.a();
                                                        i = gu1A.R;
                                                    } else {
                                                        FU1 fu1C8 = z70.c(false);
                                                        if (z3) {
                                                            c8289uq0.getClass();
                                                        }
                                                        fu1C8.a = lt1;
                                                        fu1C8.e = c5490kO1.e;
                                                        fu1C8.k = jCurrentTimeMillis;
                                                        fu1C8.l = System.currentTimeMillis();
                                                        gu1A = fu1C8.a();
                                                        i = gu1A.R;
                                                    }
                                                    c8289uq0.getClass();
                                                    if (this.a) {
                                                        FU1 fu1D5 = gu1A.d();
                                                        fu1D5.g = z70.b(gu1A);
                                                        gu1A2 = fu1D5.a();
                                                    } else {
                                                        FU1 fu1D6 = gu1A.d();
                                                        fu1D6.g = z70.b(gu1A);
                                                        gu1A2 = fu1D6.a();
                                                    }
                                                    if ("close".equalsIgnoreCase(gu1A2.O.c.d("Connection"))) {
                                                        interfaceC2747a81.h().k();
                                                    } else {
                                                        strD = gu1A2.T.d("Connection");
                                                        if (strD == null) {
                                                            strD = null;
                                                        }
                                                        if ("close".equalsIgnoreCase(strD)) {
                                                            interfaceC2747a81.h().k();
                                                        }
                                                    }
                                                    if (i != 204) {
                                                        c6026mO1 = gu1A2.U;
                                                        if (c6026mO1 != null) {
                                                            jG = c6026mO1.g();
                                                        } else {
                                                            jG = -1;
                                                        }
                                                        if (jG > 0) {
                                                            StringBuilder sb5 = new StringBuilder("HTTP ");
                                                            sb5.append(i);
                                                            sb5.append(" had non-zero Content-Length: ");
                                                            c6026mO2 = gu1A2.U;
                                                            if (c6026mO2 != null) {
                                                                lValueOf = Long.valueOf(c6026mO2.g());
                                                            } else {
                                                                lValueOf = null;
                                                            }
                                                            sb5.append(lValueOf);
                                                            throw new ProtocolException(sb5.toString());
                                                        }
                                                    } else {
                                                        c6026mO1 = gu1A2.U;
                                                        if (c6026mO1 != null) {
                                                            jG = c6026mO1.g();
                                                        } else {
                                                            jG = -1;
                                                        }
                                                        if (jG > 0) {
                                                            StringBuilder sb6 = new StringBuilder("HTTP ");
                                                            sb6.append(i);
                                                            sb6.append(" had non-zero Content-Length: ");
                                                            c6026mO2 = gu1A2.U;
                                                            if (c6026mO2 != null) {
                                                                lValueOf = Long.valueOf(c6026mO2.g());
                                                            } else {
                                                                lValueOf = null;
                                                            }
                                                            sb6.append(lValueOf);
                                                            throw new ProtocolException(sb6.toString());
                                                        }
                                                    }
                                                    return gu1A2;
                                                }
                                                fu1C = z70.c(false);
                                                if (z2) {
                                                    c8289uq0.getClass();
                                                    fu1 = fu1C;
                                                    z2 = false;
                                                } else {
                                                    fu1 = fu1C;
                                                }
                                                fu1.a = lt1;
                                                fu1.e = c5490kO1.e;
                                                fu1.k = jCurrentTimeMillis;
                                                z3 = z2;
                                                fu1.l = System.currentTimeMillis();
                                                gu1A = fu1.a();
                                                i = gu1A.R;
                                                if (i != 100) {
                                                    FU1 fu1C9 = z70.c(false);
                                                    if (z3) {
                                                        c8289uq0.getClass();
                                                    }
                                                    fu1C9.a = lt1;
                                                    fu1C9.e = c5490kO1.e;
                                                    fu1C9.k = jCurrentTimeMillis;
                                                    fu1C9.l = System.currentTimeMillis();
                                                    gu1A = fu1C9.a();
                                                    i = gu1A.R;
                                                } else {
                                                    FU1 fu1C10 = z70.c(false);
                                                    if (z3) {
                                                        c8289uq0.getClass();
                                                    }
                                                    fu1C10.a = lt1;
                                                    fu1C10.e = c5490kO1.e;
                                                    fu1C10.k = jCurrentTimeMillis;
                                                    fu1C10.l = System.currentTimeMillis();
                                                    gu1A = fu1C10.a();
                                                    i = gu1A.R;
                                                }
                                                c8289uq0.getClass();
                                                if (this.a) {
                                                    FU1 fu1D7 = gu1A.d();
                                                    fu1D7.g = z70.b(gu1A);
                                                    gu1A2 = fu1D7.a();
                                                } else {
                                                    FU1 fu1D8 = gu1A.d();
                                                    fu1D8.g = z70.b(gu1A);
                                                    gu1A2 = fu1D8.a();
                                                }
                                                if ("close".equalsIgnoreCase(gu1A2.O.c.d("Connection"))) {
                                                    interfaceC2747a81.h().k();
                                                } else {
                                                    strD = gu1A2.T.d("Connection");
                                                    if (strD == null) {
                                                        strD = null;
                                                    }
                                                    if ("close".equalsIgnoreCase(strD)) {
                                                        interfaceC2747a81.h().k();
                                                    }
                                                }
                                                if (i != 204) {
                                                    c6026mO1 = gu1A2.U;
                                                    if (c6026mO1 != null) {
                                                        jG = c6026mO1.g();
                                                    } else {
                                                        jG = -1;
                                                    }
                                                    if (jG > 0) {
                                                        StringBuilder sb7 = new StringBuilder("HTTP ");
                                                        sb7.append(i);
                                                        sb7.append(" had non-zero Content-Length: ");
                                                        c6026mO2 = gu1A2.U;
                                                        if (c6026mO2 != null) {
                                                            lValueOf = Long.valueOf(c6026mO2.g());
                                                        } else {
                                                            lValueOf = null;
                                                        }
                                                        sb7.append(lValueOf);
                                                        throw new ProtocolException(sb7.toString());
                                                    }
                                                } else {
                                                    c6026mO1 = gu1A2.U;
                                                    if (c6026mO1 != null) {
                                                        jG = c6026mO1.g();
                                                    } else {
                                                        jG = -1;
                                                    }
                                                    if (jG > 0) {
                                                        StringBuilder sb8 = new StringBuilder("HTTP ");
                                                        sb8.append(i);
                                                        sb8.append(" had non-zero Content-Length: ");
                                                        c6026mO2 = gu1A2.U;
                                                        if (c6026mO2 != null) {
                                                            lValueOf = Long.valueOf(c6026mO2.g());
                                                        } else {
                                                            lValueOf = null;
                                                        }
                                                        sb8.append(lValueOf);
                                                        throw new ProtocolException(sb8.toString());
                                                    }
                                                }
                                                return gu1A2;
                                                if (iOException != null) {
                                                    throw e;
                                                }
                                                AbstractC4887i73.a(iOException, e);
                                                throw iOException;
                                            }
                                        } catch (IOException e6) {
                                            e = e6;
                                            fu1C = fu1C2;
                                        }
                                    } catch (IOException e7) {
                                        e = e7;
                                        z5 = z4;
                                        fu1C = fu1C2;
                                    }
                                } else {
                                    z5 = z4;
                                    fu1C = fu1C2;
                                    c4420gO1.i(z70, true, false, null);
                                    if (!(c5490kO1.g != null)) {
                                        interfaceC2747a81.h().k();
                                    }
                                }
                                z = z5;
                                iOException2 = null;
                            } catch (IOException e8) {
                                e = e8;
                            }
                        } catch (IOException e9) {
                            e = e9;
                            z = true;
                            fu1C = null;
                            if (e instanceof WQ) {
                                throw e;
                            }
                            if (!z70.c) {
                                throw e;
                            }
                            z2 = z;
                            iOException = e;
                            if (fu1C != null) {
                                fu1 = fu1C;
                                fu1.a = lt1;
                                fu1.e = c5490kO1.e;
                                fu1.k = jCurrentTimeMillis;
                                z3 = z2;
                                fu1.l = System.currentTimeMillis();
                                gu1A = fu1.a();
                                i = gu1A.R;
                                if (i != 100) {
                                    FU1 fu1C11 = z70.c(false);
                                    if (z3) {
                                        c8289uq0.getClass();
                                    }
                                    fu1C11.a = lt1;
                                    fu1C11.e = c5490kO1.e;
                                    fu1C11.k = jCurrentTimeMillis;
                                    fu1C11.l = System.currentTimeMillis();
                                    gu1A = fu1C11.a();
                                    i = gu1A.R;
                                } else {
                                    FU1 fu1C12 = z70.c(false);
                                    if (z3) {
                                        c8289uq0.getClass();
                                    }
                                    fu1C12.a = lt1;
                                    fu1C12.e = c5490kO1.e;
                                    fu1C12.k = jCurrentTimeMillis;
                                    fu1C12.l = System.currentTimeMillis();
                                    gu1A = fu1C12.a();
                                    i = gu1A.R;
                                }
                                c8289uq0.getClass();
                                if (this.a) {
                                    FU1 fu1D9 = gu1A.d();
                                    fu1D9.g = z70.b(gu1A);
                                    gu1A2 = fu1D9.a();
                                } else {
                                    FU1 fu1D10 = gu1A.d();
                                    fu1D10.g = z70.b(gu1A);
                                    gu1A2 = fu1D10.a();
                                }
                                if ("close".equalsIgnoreCase(gu1A2.O.c.d("Connection"))) {
                                    interfaceC2747a81.h().k();
                                } else {
                                    strD = gu1A2.T.d("Connection");
                                    if (strD == null) {
                                        strD = null;
                                    }
                                    if ("close".equalsIgnoreCase(strD)) {
                                        interfaceC2747a81.h().k();
                                    }
                                }
                                if (i != 204) {
                                    c6026mO1 = gu1A2.U;
                                    if (c6026mO1 != null) {
                                        jG = c6026mO1.g();
                                    } else {
                                        jG = -1;
                                    }
                                    if (jG > 0) {
                                        StringBuilder sb9 = new StringBuilder("HTTP ");
                                        sb9.append(i);
                                        sb9.append(" had non-zero Content-Length: ");
                                        c6026mO2 = gu1A2.U;
                                        if (c6026mO2 != null) {
                                            lValueOf = Long.valueOf(c6026mO2.g());
                                        } else {
                                            lValueOf = null;
                                        }
                                        sb9.append(lValueOf);
                                        throw new ProtocolException(sb9.toString());
                                    }
                                } else {
                                    c6026mO1 = gu1A2.U;
                                    if (c6026mO1 != null) {
                                        jG = c6026mO1.g();
                                    } else {
                                        jG = -1;
                                    }
                                    if (jG > 0) {
                                        StringBuilder sb10 = new StringBuilder("HTTP ");
                                        sb10.append(i);
                                        sb10.append(" had non-zero Content-Length: ");
                                        c6026mO2 = gu1A2.U;
                                        if (c6026mO2 != null) {
                                            lValueOf = Long.valueOf(c6026mO2.g());
                                        } else {
                                            lValueOf = null;
                                        }
                                        sb10.append(lValueOf);
                                        throw new ProtocolException(sb10.toString());
                                    }
                                }
                                return gu1A2;
                            }
                            fu1C = z70.c(false);
                            if (z2) {
                                c8289uq0.getClass();
                                fu1 = fu1C;
                                z2 = false;
                            } else {
                                fu1 = fu1C;
                            }
                            fu1.a = lt1;
                            fu1.e = c5490kO1.e;
                            fu1.k = jCurrentTimeMillis;
                            z3 = z2;
                            fu1.l = System.currentTimeMillis();
                            gu1A = fu1.a();
                            i = gu1A.R;
                            if (i != 100) {
                                FU1 fu1C13 = z70.c(false);
                                if (z3) {
                                    c8289uq0.getClass();
                                }
                                fu1C13.a = lt1;
                                fu1C13.e = c5490kO1.e;
                                fu1C13.k = jCurrentTimeMillis;
                                fu1C13.l = System.currentTimeMillis();
                                gu1A = fu1C13.a();
                                i = gu1A.R;
                            } else {
                                FU1 fu1C14 = z70.c(false);
                                if (z3) {
                                    c8289uq0.getClass();
                                }
                                fu1C14.a = lt1;
                                fu1C14.e = c5490kO1.e;
                                fu1C14.k = jCurrentTimeMillis;
                                fu1C14.l = System.currentTimeMillis();
                                gu1A = fu1C14.a();
                                i = gu1A.R;
                            }
                            c8289uq0.getClass();
                            if (this.a) {
                                FU1 fu1D11 = gu1A.d();
                                fu1D11.g = z70.b(gu1A);
                                gu1A2 = fu1D11.a();
                            } else {
                                FU1 fu1D12 = gu1A.d();
                                fu1D12.g = z70.b(gu1A);
                                gu1A2 = fu1D12.a();
                            }
                            if ("close".equalsIgnoreCase(gu1A2.O.c.d("Connection"))) {
                                interfaceC2747a81.h().k();
                            } else {
                                strD = gu1A2.T.d("Connection");
                                if (strD == null) {
                                    strD = null;
                                }
                                if ("close".equalsIgnoreCase(strD)) {
                                    interfaceC2747a81.h().k();
                                }
                            }
                            if (i != 204) {
                                c6026mO1 = gu1A2.U;
                                if (c6026mO1 != null) {
                                    jG = c6026mO1.g();
                                } else {
                                    jG = -1;
                                }
                                if (jG > 0) {
                                    StringBuilder sb11 = new StringBuilder("HTTP ");
                                    sb11.append(i);
                                    sb11.append(" had non-zero Content-Length: ");
                                    c6026mO2 = gu1A2.U;
                                    if (c6026mO2 != null) {
                                        lValueOf = Long.valueOf(c6026mO2.g());
                                    } else {
                                        lValueOf = null;
                                    }
                                    sb11.append(lValueOf);
                                    throw new ProtocolException(sb11.toString());
                                }
                            } else {
                                c6026mO1 = gu1A2.U;
                                if (c6026mO1 != null) {
                                    jG = c6026mO1.g();
                                } else {
                                    jG = -1;
                                }
                                if (jG > 0) {
                                    StringBuilder sb12 = new StringBuilder("HTTP ");
                                    sb12.append(i);
                                    sb12.append(" had non-zero Content-Length: ");
                                    c6026mO2 = gu1A2.U;
                                    if (c6026mO2 != null) {
                                        lValueOf = Long.valueOf(c6026mO2.g());
                                    } else {
                                        lValueOf = null;
                                    }
                                    sb12.append(lValueOf);
                                    throw new ProtocolException(sb12.toString());
                                }
                            }
                            return gu1A2;
                            if (iOException != null) {
                                throw e;
                            }
                            AbstractC4887i73.a(iOException, e);
                            throw iOException;
                        }
                    }
                    try {
                        interfaceC2747a80.c();
                        z2 = z;
                        iOException = iOException2;
                        if (fu1C != null) {
                            fu1C = z70.c(false);
                            if (z2) {
                                c8289uq0.getClass();
                                fu1 = fu1C;
                                z2 = false;
                            } else {
                                fu1 = fu1C;
                            }
                            fu1.a = lt1;
                            fu1.e = c5490kO1.e;
                            fu1.k = jCurrentTimeMillis;
                            z3 = z2;
                            fu1.l = System.currentTimeMillis();
                            gu1A = fu1.a();
                            i = gu1A.R;
                            if (i != 100 || (102 <= i && i < 200)) {
                                FU1 fu1C15 = z70.c(false);
                                if (z3) {
                                    c8289uq0.getClass();
                                }
                                fu1C15.a = lt1;
                                fu1C15.e = c5490kO1.e;
                                fu1C15.k = jCurrentTimeMillis;
                                fu1C15.l = System.currentTimeMillis();
                                gu1A = fu1C15.a();
                                i = gu1A.R;
                            }
                            c8289uq0.getClass();
                            if (this.a || i != 101) {
                                FU1 fu1D13 = gu1A.d();
                                fu1D13.g = z70.b(gu1A);
                                gu1A2 = fu1D13.a();
                            } else {
                                FU1 fu1D14 = gu1A.d();
                                fu1D14.g = AbstractC5471kJ2.c;
                                gu1A2 = fu1D14.a();
                            }
                            if ("close".equalsIgnoreCase(gu1A2.O.c.d("Connection"))) {
                                interfaceC2747a81.h().k();
                            } else {
                                strD = gu1A2.T.d("Connection");
                                if (strD == null) {
                                    strD = null;
                                }
                                if ("close".equalsIgnoreCase(strD)) {
                                    interfaceC2747a81.h().k();
                                }
                            }
                            if (i != 204 || i == 205) {
                                c6026mO1 = gu1A2.U;
                                if (c6026mO1 != null) {
                                    jG = c6026mO1.g();
                                } else {
                                    jG = -1;
                                }
                                if (jG > 0) {
                                    StringBuilder sb13 = new StringBuilder("HTTP ");
                                    sb13.append(i);
                                    sb13.append(" had non-zero Content-Length: ");
                                    c6026mO2 = gu1A2.U;
                                    if (c6026mO2 != null) {
                                        lValueOf = Long.valueOf(c6026mO2.g());
                                    } else {
                                        lValueOf = null;
                                    }
                                    sb13.append(lValueOf);
                                    throw new ProtocolException(sb13.toString());
                                }
                            }
                            return gu1A2;
                        }
                        fu1 = fu1C;
                        fu1.a = lt1;
                        fu1.e = c5490kO1.e;
                        fu1.k = jCurrentTimeMillis;
                        z3 = z2;
                        fu1.l = System.currentTimeMillis();
                        gu1A = fu1.a();
                        i = gu1A.R;
                        if (i != 100) {
                            FU1 fu1C16 = z70.c(false);
                            if (z3) {
                                c8289uq0.getClass();
                            }
                            fu1C16.a = lt1;
                            fu1C16.e = c5490kO1.e;
                            fu1C16.k = jCurrentTimeMillis;
                            fu1C16.l = System.currentTimeMillis();
                            gu1A = fu1C16.a();
                            i = gu1A.R;
                        } else {
                            FU1 fu1C17 = z70.c(false);
                            if (z3) {
                                c8289uq0.getClass();
                            }
                            fu1C17.a = lt1;
                            fu1C17.e = c5490kO1.e;
                            fu1C17.k = jCurrentTimeMillis;
                            fu1C17.l = System.currentTimeMillis();
                            gu1A = fu1C17.a();
                            i = gu1A.R;
                        }
                        c8289uq0.getClass();
                        if (this.a) {
                            FU1 fu1D15 = gu1A.d();
                            fu1D15.g = z70.b(gu1A);
                            gu1A2 = fu1D15.a();
                        } else {
                            FU1 fu1D16 = gu1A.d();
                            fu1D16.g = z70.b(gu1A);
                            gu1A2 = fu1D16.a();
                        }
                        if ("close".equalsIgnoreCase(gu1A2.O.c.d("Connection"))) {
                            interfaceC2747a81.h().k();
                        } else {
                            strD = gu1A2.T.d("Connection");
                            if (strD == null) {
                                strD = null;
                            }
                            if ("close".equalsIgnoreCase(strD)) {
                                interfaceC2747a81.h().k();
                            }
                        }
                        if (i != 204) {
                            c6026mO1 = gu1A2.U;
                            if (c6026mO1 != null) {
                                jG = c6026mO1.g();
                            } else {
                                jG = -1;
                            }
                            if (jG > 0) {
                                StringBuilder sb14 = new StringBuilder("HTTP ");
                                sb14.append(i);
                                sb14.append(" had non-zero Content-Length: ");
                                c6026mO2 = gu1A2.U;
                                if (c6026mO2 != null) {
                                    lValueOf = Long.valueOf(c6026mO2.g());
                                } else {
                                    lValueOf = null;
                                }
                                sb14.append(lValueOf);
                                throw new ProtocolException(sb14.toString());
                            }
                        } else {
                            c6026mO1 = gu1A2.U;
                            if (c6026mO1 != null) {
                                jG = c6026mO1.g();
                            } else {
                                jG = -1;
                            }
                            if (jG > 0) {
                                StringBuilder sb15 = new StringBuilder("HTTP ");
                                sb15.append(i);
                                sb15.append(" had non-zero Content-Length: ");
                                c6026mO2 = gu1A2.U;
                                if (c6026mO2 != null) {
                                    lValueOf = Long.valueOf(c6026mO2.g());
                                } else {
                                    lValueOf = null;
                                }
                                sb15.append(lValueOf);
                                throw new ProtocolException(sb15.toString());
                            }
                        }
                        return gu1A2;
                        if (iOException != null) {
                            throw e;
                        }
                        AbstractC4887i73.a(iOException, e);
                        throw iOException;
                    } catch (IOException e10) {
                        try {
                            z70.d(e10);
                            throw e10;
                        } catch (IOException e11) {
                            e = e11;
                            if (e instanceof WQ) {
                                throw e;
                            }
                            if (!z70.c) {
                                throw e;
                            }
                            z2 = z;
                            iOException = e;
                            if (fu1C != null) {
                                fu1 = fu1C;
                                fu1.a = lt1;
                                fu1.e = c5490kO1.e;
                                fu1.k = jCurrentTimeMillis;
                                z3 = z2;
                                fu1.l = System.currentTimeMillis();
                                gu1A = fu1.a();
                                i = gu1A.R;
                                if (i != 100) {
                                    FU1 fu1C18 = z70.c(false);
                                    if (z3) {
                                        c8289uq0.getClass();
                                    }
                                    fu1C18.a = lt1;
                                    fu1C18.e = c5490kO1.e;
                                    fu1C18.k = jCurrentTimeMillis;
                                    fu1C18.l = System.currentTimeMillis();
                                    gu1A = fu1C18.a();
                                    i = gu1A.R;
                                } else {
                                    FU1 fu1C19 = z70.c(false);
                                    if (z3) {
                                        c8289uq0.getClass();
                                    }
                                    fu1C19.a = lt1;
                                    fu1C19.e = c5490kO1.e;
                                    fu1C19.k = jCurrentTimeMillis;
                                    fu1C19.l = System.currentTimeMillis();
                                    gu1A = fu1C19.a();
                                    i = gu1A.R;
                                }
                                c8289uq0.getClass();
                                if (this.a) {
                                    FU1 fu1D17 = gu1A.d();
                                    fu1D17.g = z70.b(gu1A);
                                    gu1A2 = fu1D17.a();
                                } else {
                                    FU1 fu1D18 = gu1A.d();
                                    fu1D18.g = z70.b(gu1A);
                                    gu1A2 = fu1D18.a();
                                }
                                if ("close".equalsIgnoreCase(gu1A2.O.c.d("Connection"))) {
                                    interfaceC2747a81.h().k();
                                } else {
                                    strD = gu1A2.T.d("Connection");
                                    if (strD == null) {
                                        strD = null;
                                    }
                                    if ("close".equalsIgnoreCase(strD)) {
                                        interfaceC2747a81.h().k();
                                    }
                                }
                                if (i != 204) {
                                    c6026mO1 = gu1A2.U;
                                    if (c6026mO1 != null) {
                                        jG = c6026mO1.g();
                                    } else {
                                        jG = -1;
                                    }
                                    if (jG > 0) {
                                        StringBuilder sb16 = new StringBuilder("HTTP ");
                                        sb16.append(i);
                                        sb16.append(" had non-zero Content-Length: ");
                                        c6026mO2 = gu1A2.U;
                                        if (c6026mO2 != null) {
                                            lValueOf = Long.valueOf(c6026mO2.g());
                                        } else {
                                            lValueOf = null;
                                        }
                                        sb16.append(lValueOf);
                                        throw new ProtocolException(sb16.toString());
                                    }
                                } else {
                                    c6026mO1 = gu1A2.U;
                                    if (c6026mO1 != null) {
                                        jG = c6026mO1.g();
                                    } else {
                                        jG = -1;
                                    }
                                    if (jG > 0) {
                                        StringBuilder sb17 = new StringBuilder("HTTP ");
                                        sb17.append(i);
                                        sb17.append(" had non-zero Content-Length: ");
                                        c6026mO2 = gu1A2.U;
                                        if (c6026mO2 != null) {
                                            lValueOf = Long.valueOf(c6026mO2.g());
                                        } else {
                                            lValueOf = null;
                                        }
                                        sb17.append(lValueOf);
                                        throw new ProtocolException(sb17.toString());
                                    }
                                }
                                return gu1A2;
                            }
                            fu1C = z70.c(false);
                            if (z2) {
                                c8289uq0.getClass();
                                fu1 = fu1C;
                                z2 = false;
                            } else {
                                fu1 = fu1C;
                            }
                            fu1.a = lt1;
                            fu1.e = c5490kO1.e;
                            fu1.k = jCurrentTimeMillis;
                            z3 = z2;
                            fu1.l = System.currentTimeMillis();
                            gu1A = fu1.a();
                            i = gu1A.R;
                            if (i != 100) {
                                FU1 fu1C110 = z70.c(false);
                                if (z3) {
                                    c8289uq0.getClass();
                                }
                                fu1C110.a = lt1;
                                fu1C110.e = c5490kO1.e;
                                fu1C110.k = jCurrentTimeMillis;
                                fu1C110.l = System.currentTimeMillis();
                                gu1A = fu1C110.a();
                                i = gu1A.R;
                            } else {
                                FU1 fu1C111 = z70.c(false);
                                if (z3) {
                                    c8289uq0.getClass();
                                }
                                fu1C111.a = lt1;
                                fu1C111.e = c5490kO1.e;
                                fu1C111.k = jCurrentTimeMillis;
                                fu1C111.l = System.currentTimeMillis();
                                gu1A = fu1C111.a();
                                i = gu1A.R;
                            }
                            c8289uq0.getClass();
                            if (this.a) {
                                FU1 fu1D19 = gu1A.d();
                                fu1D19.g = z70.b(gu1A);
                                gu1A2 = fu1D19.a();
                            } else {
                                FU1 fu1D110 = gu1A.d();
                                fu1D110.g = z70.b(gu1A);
                                gu1A2 = fu1D110.a();
                            }
                            if ("close".equalsIgnoreCase(gu1A2.O.c.d("Connection"))) {
                                interfaceC2747a81.h().k();
                            } else {
                                strD = gu1A2.T.d("Connection");
                                if (strD == null) {
                                    strD = null;
                                }
                                if ("close".equalsIgnoreCase(strD)) {
                                    interfaceC2747a81.h().k();
                                }
                            }
                            if (i != 204) {
                                c6026mO1 = gu1A2.U;
                                if (c6026mO1 != null) {
                                    jG = c6026mO1.g();
                                } else {
                                    jG = -1;
                                }
                                if (jG > 0) {
                                    StringBuilder sb18 = new StringBuilder("HTTP ");
                                    sb18.append(i);
                                    sb18.append(" had non-zero Content-Length: ");
                                    c6026mO2 = gu1A2.U;
                                    if (c6026mO2 != null) {
                                        lValueOf = Long.valueOf(c6026mO2.g());
                                    } else {
                                        lValueOf = null;
                                    }
                                    sb18.append(lValueOf);
                                    throw new ProtocolException(sb18.toString());
                                }
                            } else {
                                c6026mO1 = gu1A2.U;
                                if (c6026mO1 != null) {
                                    jG = c6026mO1.g();
                                } else {
                                    jG = -1;
                                }
                                if (jG > 0) {
                                    StringBuilder sb19 = new StringBuilder("HTTP ");
                                    sb19.append(i);
                                    sb19.append(" had non-zero Content-Length: ");
                                    c6026mO2 = gu1A2.U;
                                    if (c6026mO2 != null) {
                                        lValueOf = Long.valueOf(c6026mO2.g());
                                    } else {
                                        lValueOf = null;
                                    }
                                    sb19.append(lValueOf);
                                    throw new ProtocolException(sb19.toString());
                                }
                            }
                            return gu1A2;
                            if (iOException != null) {
                                throw e;
                            }
                            AbstractC4887i73.a(iOException, e);
                            throw iOException;
                        }
                    }
                } catch (IOException e12) {
                    e = e12;
                    z = true;
                    fu1C = null;
                    if (e instanceof WQ) {
                        throw e;
                    }
                    if (!z70.c) {
                        throw e;
                    }
                    z2 = z;
                    iOException = e;
                    if (fu1C != null) {
                        fu1 = fu1C;
                        fu1.a = lt1;
                        fu1.e = c5490kO1.e;
                        fu1.k = jCurrentTimeMillis;
                        z3 = z2;
                        fu1.l = System.currentTimeMillis();
                        gu1A = fu1.a();
                        i = gu1A.R;
                        if (i != 100) {
                            FU1 fu1C112 = z70.c(false);
                            if (z3) {
                                c8289uq0.getClass();
                            }
                            fu1C112.a = lt1;
                            fu1C112.e = c5490kO1.e;
                            fu1C112.k = jCurrentTimeMillis;
                            fu1C112.l = System.currentTimeMillis();
                            gu1A = fu1C112.a();
                            i = gu1A.R;
                        } else {
                            FU1 fu1C113 = z70.c(false);
                            if (z3) {
                                c8289uq0.getClass();
                            }
                            fu1C113.a = lt1;
                            fu1C113.e = c5490kO1.e;
                            fu1C113.k = jCurrentTimeMillis;
                            fu1C113.l = System.currentTimeMillis();
                            gu1A = fu1C113.a();
                            i = gu1A.R;
                        }
                        c8289uq0.getClass();
                        if (this.a) {
                            FU1 fu1D111 = gu1A.d();
                            fu1D111.g = z70.b(gu1A);
                            gu1A2 = fu1D111.a();
                        } else {
                            FU1 fu1D112 = gu1A.d();
                            fu1D112.g = z70.b(gu1A);
                            gu1A2 = fu1D112.a();
                        }
                        if ("close".equalsIgnoreCase(gu1A2.O.c.d("Connection"))) {
                            interfaceC2747a81.h().k();
                        } else {
                            strD = gu1A2.T.d("Connection");
                            if (strD == null) {
                                strD = null;
                            }
                            if ("close".equalsIgnoreCase(strD)) {
                                interfaceC2747a81.h().k();
                            }
                        }
                        if (i != 204) {
                            c6026mO1 = gu1A2.U;
                            if (c6026mO1 != null) {
                                jG = c6026mO1.g();
                            } else {
                                jG = -1;
                            }
                            if (jG > 0) {
                                StringBuilder sb110 = new StringBuilder("HTTP ");
                                sb110.append(i);
                                sb110.append(" had non-zero Content-Length: ");
                                c6026mO2 = gu1A2.U;
                                if (c6026mO2 != null) {
                                    lValueOf = Long.valueOf(c6026mO2.g());
                                } else {
                                    lValueOf = null;
                                }
                                sb110.append(lValueOf);
                                throw new ProtocolException(sb110.toString());
                            }
                        } else {
                            c6026mO1 = gu1A2.U;
                            if (c6026mO1 != null) {
                                jG = c6026mO1.g();
                            } else {
                                jG = -1;
                            }
                            if (jG > 0) {
                                StringBuilder sb111 = new StringBuilder("HTTP ");
                                sb111.append(i);
                                sb111.append(" had non-zero Content-Length: ");
                                c6026mO2 = gu1A2.U;
                                if (c6026mO2 != null) {
                                    lValueOf = Long.valueOf(c6026mO2.g());
                                } else {
                                    lValueOf = null;
                                }
                                sb111.append(lValueOf);
                                throw new ProtocolException(sb111.toString());
                            }
                        }
                        return gu1A2;
                    }
                    fu1C = z70.c(false);
                    if (z2) {
                        c8289uq0.getClass();
                        fu1 = fu1C;
                        z2 = false;
                    } else {
                        fu1 = fu1C;
                    }
                    fu1.a = lt1;
                    fu1.e = c5490kO1.e;
                    fu1.k = jCurrentTimeMillis;
                    z3 = z2;
                    fu1.l = System.currentTimeMillis();
                    gu1A = fu1.a();
                    i = gu1A.R;
                    if (i != 100) {
                        FU1 fu1C114 = z70.c(false);
                        if (z3) {
                            c8289uq0.getClass();
                        }
                        fu1C114.a = lt1;
                        fu1C114.e = c5490kO1.e;
                        fu1C114.k = jCurrentTimeMillis;
                        fu1C114.l = System.currentTimeMillis();
                        gu1A = fu1C114.a();
                        i = gu1A.R;
                    } else {
                        FU1 fu1C115 = z70.c(false);
                        if (z3) {
                            c8289uq0.getClass();
                        }
                        fu1C115.a = lt1;
                        fu1C115.e = c5490kO1.e;
                        fu1C115.k = jCurrentTimeMillis;
                        fu1C115.l = System.currentTimeMillis();
                        gu1A = fu1C115.a();
                        i = gu1A.R;
                    }
                    c8289uq0.getClass();
                    if (this.a) {
                        FU1 fu1D113 = gu1A.d();
                        fu1D113.g = z70.b(gu1A);
                        gu1A2 = fu1D113.a();
                    } else {
                        FU1 fu1D114 = gu1A.d();
                        fu1D114.g = z70.b(gu1A);
                        gu1A2 = fu1D114.a();
                    }
                    if ("close".equalsIgnoreCase(gu1A2.O.c.d("Connection"))) {
                        interfaceC2747a81.h().k();
                    } else {
                        strD = gu1A2.T.d("Connection");
                        if (strD == null) {
                            strD = null;
                        }
                        if ("close".equalsIgnoreCase(strD)) {
                            interfaceC2747a81.h().k();
                        }
                    }
                    if (i != 204) {
                        c6026mO1 = gu1A2.U;
                        if (c6026mO1 != null) {
                            jG = c6026mO1.g();
                        } else {
                            jG = -1;
                        }
                        if (jG > 0) {
                            StringBuilder sb112 = new StringBuilder("HTTP ");
                            sb112.append(i);
                            sb112.append(" had non-zero Content-Length: ");
                            c6026mO2 = gu1A2.U;
                            if (c6026mO2 != null) {
                                lValueOf = Long.valueOf(c6026mO2.g());
                            } else {
                                lValueOf = null;
                            }
                            sb112.append(lValueOf);
                            throw new ProtocolException(sb112.toString());
                        }
                    } else {
                        c6026mO1 = gu1A2.U;
                        if (c6026mO1 != null) {
                            jG = c6026mO1.g();
                        } else {
                            jG = -1;
                        }
                        if (jG > 0) {
                            StringBuilder sb113 = new StringBuilder("HTTP ");
                            sb113.append(i);
                            sb113.append(" had non-zero Content-Length: ");
                            c6026mO2 = gu1A2.U;
                            if (c6026mO2 != null) {
                                lValueOf = Long.valueOf(c6026mO2.g());
                            } else {
                                lValueOf = null;
                            }
                            sb113.append(lValueOf);
                            throw new ProtocolException(sb113.toString());
                        }
                    }
                    return gu1A2;
                    if (iOException != null) {
                        throw e;
                    }
                    AbstractC4887i73.a(iOException, e);
                    throw iOException;
                }
            } catch (IOException e13) {
                e = e13;
            }
        } catch (IOException e14) {
            c8289uq0.getClass();
            z70.d(e14);
            throw e14;
        }
    }
}
