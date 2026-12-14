package defpackage;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: renamed from: Re2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1788Re2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C2659Zo1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1788Re2(C2659Zo1 c2659Zo1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c2659Zo1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C1788Re2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C1788Re2(this.S, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:65:0x0161  */
    /* JADX WARN: Code duplicated, block: B:66:0x0162 A[Catch: all -> 0x006f, Exception -> 0x0072, TRY_LEAVE, TryCatch #8 {Exception -> 0x0072, blocks: (B:6:0x002d, B:12:0x003e, B:28:0x0086, B:31:0x00b1, B:34:0x00b9, B:37:0x00c7, B:42:0x00d2, B:44:0x00d8, B:45:0x00f7, B:48:0x0108, B:63:0x015b, B:66:0x0162, B:27:0x0075), top: B:90:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:83:0x01a0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x01a7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws Throwable {
        Socket socket;
        C1372Ne2 c1372Ne2C;
        Socket socket2;
        Object c1476Oe2 = "STARTTLS";
        Gg3.i(obj);
        C2659Zo1 c2659Zo1 = this.S;
        String strC = ((R40) c2659Zo1.P).c();
        R40 r40 = (R40) c2659Zo1.P;
        int iD = r40.d();
        if (AbstractC8011tn2.o(strC)) {
            return new C1372Ne2("SMTP host set nahi hai — Settings → Email me address aur app password bharo.", true);
        }
        SSLSocket sSLSocket = null;
        SSLSocket sSLSocket2 = null;
        try {
            try {
                try {
                    if (r40.d() == 465) {
                        SSLSocket sSLSocket3 = (SSLSocket) SSLSocketFactory.getDefault().createSocket();
                        sSLSocket3.connect(new InetSocketAddress(strC, iD), 15000);
                        sSLSocket3.setSoTimeout(30000);
                        sSLSocket3.startHandshake();
                        try {
                            boolean zG = C2659Zo1.g(c2659Zo1, strC, sSLSocket3);
                            socket = sSLSocket3;
                            if (!zG) {
                                c1476Oe2 = C2659Zo1.d(c2659Zo1, strC);
                                sSLSocket3.close();
                            }
                            return c1476Oe2;
                        } catch (Exception e) {
                            e = e;
                            sSLSocket2 = sSLSocket3;
                            e.getMessage();
                            C1372Ne2 c1372Ne2 = new C1372Ne2("Mail server se baat nahi ho payi (" + e.getClass().getSimpleName() + ": " + e.getMessage() + "). Internet check karo, ya Settings → Email me host/port dekho.", false);
                            if (sSLSocket2 != null) {
                                try {
                                    sSLSocket2.close();
                                } catch (Throwable unused) {
                                }
                            }
                            return c1372Ne2;
                        } catch (Throwable th) {
                            th = th;
                            sSLSocket = sSLSocket3;
                            if (sSLSocket != null) {
                                try {
                                    sSLSocket.close();
                                } catch (Throwable unused2) {
                                }
                            }
                            throw th;
                        }
                    }
                    Socket socket3 = new Socket();
                    socket3.connect(new InetSocketAddress(strC, iD), 15000);
                    socket3.setSoTimeout(30000);
                    socket = socket3;
                    Socket socket4 = socket;
                    InputStream inputStream = socket4.getInputStream();
                    Charset charset = StandardCharsets.UTF_8;
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, charset));
                    OutputStreamWriter outputStreamWriter = new OutputStreamWriter(socket4.getOutputStream(), charset);
                    C1372Ne2 c1372Ne2J = C2659Zo1.j(bufferedReader, 220);
                    if (c1372Ne2J != null) {
                        socket4.close();
                        return c1372Ne2J;
                    }
                    String strF = C2659Zo1.f(c2659Zo1, bufferedReader, outputStreamWriter);
                    if (strF != null) {
                        if (r40.d() == 465) {
                            c1372Ne2C = C2659Zo1.c(c2659Zo1, bufferedReader, outputStreamWriter, strF);
                            if (c1372Ne2C != null) {
                                socket2 = socket4;
                                socket2.close();
                                return c1372Ne2C;
                            }
                            c1476Oe2 = new C1476Oe2("verified");
                            try {
                                C2659Zo1.w(outputStreamWriter, "QUIT");
                            } catch (Throwable unused3) {
                            }
                        } else {
                            if (AbstractC5868ln2.x(strF, "STARTTLS", true)) {
                                c1372Ne2C = C2659Zo1.h(bufferedReader, outputStreamWriter, "STARTTLS", 220);
                                socket2 = socket4;
                                if (c1372Ne2C == null) {
                                    SSLSocket sSLSocket4 = (SSLSocket) ((SSLSocketFactory) SSLSocketFactory.getDefault()).createSocket(socket4, strC, iD, true);
                                    sSLSocket4.setSoTimeout(30000);
                                    sSLSocket4.startHandshake();
                                    try {
                                        if (C2659Zo1.g(c2659Zo1, strC, sSLSocket4)) {
                                            bufferedReader = new BufferedReader(new InputStreamReader(sSLSocket4.getInputStream(), charset));
                                            outputStreamWriter = new OutputStreamWriter(sSLSocket4.getOutputStream(), charset);
                                            strF = C2659Zo1.f(c2659Zo1, bufferedReader, outputStreamWriter);
                                            if (strF == null) {
                                                c1476Oe2 = new C1372Ne2(strC.concat(" ne EHLO accept nahi kiya — host/port galat lag raha hai (Settings → Email)."), false);
                                            } else {
                                                socket4 = sSLSocket4;
                                                c1372Ne2C = C2659Zo1.c(c2659Zo1, bufferedReader, outputStreamWriter, strF);
                                                if (c1372Ne2C != null) {
                                                    socket2 = socket4;
                                                } else {
                                                    c1476Oe2 = new C1476Oe2("verified");
                                                    C2659Zo1.w(outputStreamWriter, "QUIT");
                                                }
                                            }
                                        } else {
                                            c1476Oe2 = C2659Zo1.d(c2659Zo1, strC);
                                        }
                                        sSLSocket4.close();
                                    } catch (Exception e2) {
                                        e = e2;
                                        sSLSocket2 = sSLSocket4;
                                        e.getMessage();
                                        C1372Ne2 c1372Ne3 = new C1372Ne2("Mail server se baat nahi ho payi (" + e.getClass().getSimpleName() + ": " + e.getMessage() + "). Internet check karo, ya Settings → Email me host/port dekho.", false);
                                        if (sSLSocket2 != null) {
                                            sSLSocket2.close();
                                        }
                                        return c1372Ne3;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        sSLSocket = sSLSocket4;
                                        if (sSLSocket != null) {
                                            sSLSocket.close();
                                        }
                                        throw th;
                                    }
                                }
                                socket2.close();
                                return c1372Ne2C;
                            }
                            c1476Oe2 = new C1372Ne2(strC + ":" + iD + " pe TLS available nahi hai — Maya bina encryption password nahi bhejegi. Settings → Email me port 465 try karo.", true);
                        }
                        return c1476Oe2;
                    }
                    c1476Oe2 = new C1372Ne2(strC.concat(" ne EHLO accept nahi kiya — host/port galat lag raha hai (Settings → Email)."), false);
                    socket4.close();
                    return c1476Oe2;
                } catch (Throwable unused4) {
                    return c1476Oe2;
                }
            } catch (Exception e3) {
                e = e3;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
