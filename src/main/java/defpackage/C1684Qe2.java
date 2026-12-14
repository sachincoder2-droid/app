package defpackage;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.time.format.DateTimeFormatter;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: renamed from: Qe2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1684Qe2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ List S;
    public final /* synthetic */ C2659Zo1 T;
    public final /* synthetic */ List U;
    public final /* synthetic */ String V;
    public final /* synthetic */ String W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1684Qe2(List list, C2659Zo1 c2659Zo1, List list2, String str, String str2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = list;
        this.T = c2659Zo1;
        this.U = list2;
        this.V = str;
        this.W = str2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C1684Qe2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C1684Qe2(this.S, this.T, this.U, this.V, this.W, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0283 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:112:0x0206 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:113:0x0204 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:114:? A[LOOP:0: B:73:0x01d8->B:114:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:69:0x01ae A[Catch: all -> 0x009d, Exception -> 0x00a0, TRY_ENTER, TryCatch #0 {Exception -> 0x00a0, blocks: (B:16:0x008e, B:18:0x0094, B:31:0x00be, B:34:0x00ed, B:37:0x00f5, B:38:0x0100, B:43:0x0111, B:45:0x0118, B:46:0x0139, B:50:0x014b, B:66:0x01a2, B:69:0x01ae, B:72:0x01ce, B:73:0x01d8, B:75:0x01de, B:78:0x0206, B:81:0x0215, B:84:0x0240), top: B:99:0x008e }] */
    /* JADX WARN: Code duplicated, block: B:71:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:72:0x01ce A[Catch: all -> 0x009d, Exception -> 0x00a0, TryCatch #0 {Exception -> 0x00a0, blocks: (B:16:0x008e, B:18:0x0094, B:31:0x00be, B:34:0x00ed, B:37:0x00f5, B:38:0x0100, B:43:0x0111, B:45:0x0118, B:46:0x0139, B:50:0x014b, B:66:0x01a2, B:69:0x01ae, B:72:0x01ce, B:73:0x01d8, B:75:0x01de, B:78:0x0206, B:81:0x0215, B:84:0x0240), top: B:99:0x008e }] */
    /* JADX WARN: Code duplicated, block: B:75:0x01de A[Catch: all -> 0x009d, Exception -> 0x00a0, TryCatch #0 {Exception -> 0x00a0, blocks: (B:16:0x008e, B:18:0x0094, B:31:0x00be, B:34:0x00ed, B:37:0x00f5, B:38:0x0100, B:43:0x0111, B:45:0x0118, B:46:0x0139, B:50:0x014b, B:66:0x01a2, B:69:0x01ae, B:72:0x01ce, B:73:0x01d8, B:75:0x01de, B:78:0x0206, B:81:0x0215, B:84:0x0240), top: B:99:0x008e }] */
    /* JADX WARN: Code duplicated, block: B:80:0x0214 A[EDGE_INSN: B:80:0x0214->B:100:0x0247 BREAK  A[LOOP:0: B:73:0x01d8->B:114:?]] */
    /* JADX WARN: Code duplicated, block: B:81:0x0215 A[Catch: all -> 0x009d, Exception -> 0x00a0, TryCatch #0 {Exception -> 0x00a0, blocks: (B:16:0x008e, B:18:0x0094, B:31:0x00be, B:34:0x00ed, B:37:0x00f5, B:38:0x0100, B:43:0x0111, B:45:0x0118, B:46:0x0139, B:50:0x014b, B:66:0x01a2, B:69:0x01ae, B:72:0x01ce, B:73:0x01d8, B:75:0x01de, B:78:0x0206, B:81:0x0215, B:84:0x0240), top: B:99:0x008e }] */
    /* JADX WARN: Code duplicated, block: B:83:0x023f A[EDGE_INSN: B:83:0x023f->B:100:0x0247 BREAK  A[LOOP:0: B:73:0x01d8->B:114:?]] */
    /* JADX WARN: Code duplicated, block: B:84:0x0240 A[Catch: all -> 0x009d, Exception -> 0x00a0, EDGE_INSN: B:84:0x0240->B:100:0x0247 BREAK  A[LOOP:0: B:73:0x01d8->B:114:?], TRY_LEAVE, TryCatch #0 {Exception -> 0x00a0, blocks: (B:16:0x008e, B:18:0x0094, B:31:0x00be, B:34:0x00ed, B:37:0x00f5, B:38:0x0100, B:43:0x0111, B:45:0x0118, B:46:0x0139, B:50:0x014b, B:66:0x01a2, B:69:0x01ae, B:72:0x01ce, B:73:0x01d8, B:75:0x01de, B:78:0x0206, B:81:0x0215, B:84:0x0240), top: B:99:0x008e }] */
    /* JADX WARN: Instruction removed from duplicated block: B:69:0x01ae, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:75:0x01de, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v10, types: [java.net.Socket] */
    /* JADX WARN: Type inference failed for: r15v12 */
    /* JADX WARN: Type inference failed for: r15v13 */
    /* JADX WARN: Type inference failed for: r15v14, types: [java.net.Socket] */
    /* JADX WARN: Type inference failed for: r15v17, types: [java.net.Socket, javax.net.ssl.SSLSocket] */
    /* JADX WARN: Type inference failed for: r15v19 */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v3, types: [java.net.Socket] */
    /* JADX WARN: Type inference failed for: r15v8 */
    /* JADX WARN: Type inference failed for: r15v9, types: [java.net.Socket] */
    /* JADX WARN: Type inference failed for: r1v8, types: [javax.net.ssl.SSLSocketFactory] */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws Throwable {
        SSLSocket sSLSocket;
        ?? r15;
        C1372Ne2 c1372Ne2;
        BufferedReader bufferedReader;
        C1372Ne2 c1372Ne2C;
        C1372Ne2 c1372Ne2H;
        Iterator it;
        C1372Ne2 c1372Ne2H2;
        Object objH = ">";
        Gg3.i(obj);
        List list = this.S;
        if (list.isEmpty()) {
            return new C1372Ne2("Koi valid email address nahi mila.", true);
        }
        UUID uuidRandomUUID = UUID.randomUUID();
        C2659Zo1 c2659Zo1 = this.T;
        String str = uuidRandomUUID + "@" + AbstractC5868ln2.h0(((R40) c2659Zo1.P).a, '@', "maya.local");
        List list2 = this.U;
        String str2 = this.V;
        String str3 = this.W;
        R40 r40 = (R40) c2659Zo1.P;
        String strC = r40.c();
        int iD = r40.d();
        try {
            if (AbstractC8011tn2.o(strC)) {
                return new C1372Ne2("SMTP host set nahi hai — Settings → Email me address aur app password bharo.", true);
            }
            try {
                try {
                    if (r40.d() == 465) {
                        r15 = (SSLSocket) SSLSocketFactory.getDefault().createSocket();
                        r15.connect(new InetSocketAddress(strC, iD), 15000);
                        r15.setSoTimeout(30000);
                        r15.startHandshake();
                        try {
                            boolean zG = C2659Zo1.g(c2659Zo1, strC, r15);
                            r15 = r15;
                            if (!zG) {
                                objH = C2659Zo1.d(c2659Zo1, strC);
                            }
                            r15.close();
                            return objH;
                        } catch (Exception e) {
                            e = e;
                            e.getMessage();
                            c1372Ne2 = new C1372Ne2("Mail server se baat nahi ho payi (" + e.getClass().getSimpleName() + ": " + e.getMessage() + "). Internet check karo, ya Settings → Email me host/port dekho.", false);
                            if (r15 != 0) {
                                try {
                                    r15.close();
                                } catch (Throwable unused) {
                                }
                            }
                            return c1372Ne2;
                        }
                    }
                    Socket socket = new Socket();
                    socket.connect(new InetSocketAddress(strC, iD), 15000);
                    socket.setSoTimeout(30000);
                    r15 = socket;
                    InputStream inputStream = r15.getInputStream();
                    Charset charset = StandardCharsets.UTF_8;
                    BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(inputStream, charset));
                    OutputStreamWriter outputStreamWriter = new OutputStreamWriter(r15.getOutputStream(), charset);
                    C1372Ne2 c1372Ne2J = C2659Zo1.j(bufferedReader2, 220);
                    if (c1372Ne2J != null) {
                        r15.close();
                        return c1372Ne2J;
                    }
                    String strF = C2659Zo1.f(c2659Zo1, bufferedReader2, outputStreamWriter);
                    if (strF != null) {
                        if (r40.d() == 465) {
                            bufferedReader = bufferedReader2;
                            c1372Ne2C = C2659Zo1.c(c2659Zo1, bufferedReader, outputStreamWriter, strF);
                            if (c1372Ne2C != null) {
                                r15.close();
                                return c1372Ne2C;
                            }
                            c1372Ne2H = C2659Zo1.h(bufferedReader, outputStreamWriter, "MAIL FROM:<" + r40.a + ">", 250);
                            if (c1372Ne2H != null) {
                                it = AbstractC6552oM.c0(list2, list).iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        objH = C2659Zo1.h(bufferedReader, outputStreamWriter, "DATA", 354);
                                        if (objH != null) {
                                            DateTimeFormatter dateTimeFormatter = C8515vg1.a;
                                            outputStreamWriter.write(C8515vg1.b(r40.a, r40.a(), list, list2, str2, str3, str));
                                            outputStreamWriter.write(".\r\n");
                                            outputStreamWriter.flush();
                                            objH = C2659Zo1.j(bufferedReader, 250);
                                            if (objH != null) {
                                                objH = new C1476Oe2(str);
                                                break;
                                            }
                                            break;
                                        }
                                        break;
                                    }
                                    c1372Ne2H2 = C2659Zo1.h(bufferedReader, outputStreamWriter, "RCPT TO:<" + ((String) it.next()) + ">", 250, 251);
                                    if (c1372Ne2H2 != null) {
                                        objH = c1372Ne2H2;
                                        break;
                                    }
                                }
                            } else {
                                objH = c1372Ne2H;
                            }
                            try {
                                C2659Zo1.w(outputStreamWriter, "QUIT");
                            } catch (Throwable unused2) {
                            }
                        } else if (AbstractC5868ln2.x(strF, "STARTTLS", true)) {
                            c1372Ne2 = C2659Zo1.h(bufferedReader2, outputStreamWriter, "STARTTLS", 220);
                            if (c1372Ne2 != null) {
                                r15.close();
                                return c1372Ne2;
                            }
                            SSLSocket sSLSocket2 = (SSLSocket) ((SSLSocketFactory) SSLSocketFactory.getDefault()).createSocket(r15, strC, iD, true);
                            sSLSocket2.setSoTimeout(30000);
                            sSLSocket2.startHandshake();
                            try {
                                if (C2659Zo1.g(c2659Zo1, strC, sSLSocket2)) {
                                    bufferedReader2 = new BufferedReader(new InputStreamReader(sSLSocket2.getInputStream(), charset));
                                    OutputStreamWriter outputStreamWriter2 = new OutputStreamWriter(sSLSocket2.getOutputStream(), charset);
                                    strF = C2659Zo1.f(c2659Zo1, bufferedReader2, outputStreamWriter2);
                                    if (strF == null) {
                                        objH = new C1372Ne2(strC.concat(" ne EHLO accept nahi kiya — host/port galat lag raha hai (Settings → Email)."), false);
                                    } else {
                                        r15 = sSLSocket2;
                                        outputStreamWriter = outputStreamWriter2;
                                        bufferedReader = bufferedReader2;
                                        c1372Ne2C = C2659Zo1.c(c2659Zo1, bufferedReader, outputStreamWriter, strF);
                                        if (c1372Ne2C != null) {
                                            r15.close();
                                            return c1372Ne2C;
                                        }
                                        c1372Ne2H = C2659Zo1.h(bufferedReader, outputStreamWriter, "MAIL FROM:<" + r40.a + ">", 250);
                                        if (c1372Ne2H != null) {
                                            it = AbstractC6552oM.c0(list2, list).iterator();
                                            while (true) {
                                                if (it.hasNext()) {
                                                    objH = C2659Zo1.h(bufferedReader, outputStreamWriter, "DATA", 354);
                                                    if (objH != null) {
                                                        DateTimeFormatter dateTimeFormatter2 = C8515vg1.a;
                                                        outputStreamWriter.write(C8515vg1.b(r40.a, r40.a(), list, list2, str2, str3, str));
                                                        outputStreamWriter.write(".\r\n");
                                                        outputStreamWriter.flush();
                                                        objH = C2659Zo1.j(bufferedReader, 250);
                                                        if (objH != null) {
                                                            objH = new C1476Oe2(str);
                                                            break;
                                                        }
                                                        break;
                                                        break;
                                                    }
                                                    break;
                                                    break;
                                                }
                                                c1372Ne2H2 = C2659Zo1.h(bufferedReader, outputStreamWriter, "RCPT TO:<" + ((String) it.next()) + ">", 250, 251);
                                                if (c1372Ne2H2 != null) {
                                                    objH = c1372Ne2H2;
                                                    break;
                                                }
                                            }
                                        } else {
                                            objH = c1372Ne2H;
                                        }
                                        C2659Zo1.w(outputStreamWriter, "QUIT");
                                    }
                                } else {
                                    objH = C2659Zo1.d(c2659Zo1, strC);
                                }
                                sSLSocket2.close();
                            } catch (Exception e2) {
                                e = e2;
                                r15 = sSLSocket2;
                                e.getMessage();
                                c1372Ne2 = new C1372Ne2("Mail server se baat nahi ho payi (" + e.getClass().getSimpleName() + ": " + e.getMessage() + "). Internet check karo, ya Settings → Email me host/port dekho.", false);
                                if (r15 != 0) {
                                    r15.close();
                                }
                                return c1372Ne2;
                            } catch (Throwable th) {
                                th = th;
                                sSLSocket = sSLSocket2;
                                if (sSLSocket != null) {
                                    try {
                                        sSLSocket.close();
                                    } catch (Throwable unused3) {
                                    }
                                }
                                throw th;
                            }
                        } else {
                            objH = new C1372Ne2(strC + ":" + iD + " pe TLS available nahi hai — Maya bina encryption password nahi bhejegi. Settings → Email me port 465 try karo.", true);
                        }
                        return objH;
                    }
                    objH = new C1372Ne2(strC.concat(" ne EHLO accept nahi kiya — host/port galat lag raha hai (Settings → Email)."), false);
                    r15.close();
                    return objH;
                } catch (Throwable unused4) {
                    return objH;
                }
            } catch (Exception e3) {
                e = e3;
                r15 = 0;
            } catch (Throwable th2) {
                th = th2;
                sSLSocket = null;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
