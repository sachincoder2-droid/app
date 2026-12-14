package defpackage;

import android.util.Log;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.Security;
import java.security.cert.X509Certificate;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: classes2.dex */
public class ZE1 {
    public static volatile ZE1 a;
    public static final Logger b;

    /* JADX WARN: Code duplicated, block: B:25:0x006e A[PHI: r1
  0x006e: PHI (r1v3 ZE1) = (r1v1 ZE1), (r1v0 ZE1), (r1v4 ZE1) binds: [B:64:0x0132, B:23:0x0067, B:24:0x0069] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:34:0x0092  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:42:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:44:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:46:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:47:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:50:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:52:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:53:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:56:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:61:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:66:0x0136  */
    static {
        ZE1 ze1;
        ZE1 qd0 = null;
        if (C6718oz0.k()) {
            for (Map.Entry entry : AbstractC0110Bb.b.entrySet()) {
                String str = (String) entry.getKey();
                String str2 = (String) entry.getValue();
                Logger logger = Logger.getLogger(str);
                if (AbstractC0110Bb.a.add(logger)) {
                    logger.setUseParentHandlers(false);
                    logger.setLevel(Log.isLoggable(str2, 3) ? Level.FINE : Log.isLoggable(str2, 4) ? Level.INFO : Level.WARNING);
                    logger.addHandler(C0214Cb.a);
                }
            }
            ze1 = H9.d ? new H9() : null;
            if (ze1 == null) {
                if (C1877Sb.e) {
                    qd0 = new C1877Sb();
                }
                ze1 = qd0;
            }
        } else if ("Conscrypt".equals(Security.getProviders()[0].getName())) {
            ze1 = QR.d ? new QR() : null;
            if (ze1 == null) {
                if (!"BC".equals(Security.getProviders()[0].getName())) {
                    if (C8560vr.d) {
                        ze1 = new C8560vr();
                    } else {
                        ze1 = null;
                    }
                    if (ze1 == null) {
                        if ("OpenJSSE".equals(Security.getProviders()[0].getName())) {
                            if (C1847Rt1.d) {
                                ze1 = new C1847Rt1();
                            } else {
                                ze1 = null;
                            }
                            if (ze1 == null) {
                                if (RD0.c) {
                                    ze1 = new RD0();
                                } else {
                                    ze1 = null;
                                }
                                if (ze1 == null) {
                                    if (Integer.parseInt(System.getProperty("java.specification.version", "unknown")) < 9) {
                                        Class<?> cls = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
                                        qd0 = new QD0(cls.getMethod("put", SSLSocket.class, Class.forName("org.eclipse.jetty.alpn.ALPN$Provider", true, null)), cls.getMethod("get", SSLSocket.class), cls.getMethod("remove", SSLSocket.class), Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider", true, null), Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider", true, null));
                                    }
                                    if (qd0 != null) {
                                        ze1 = qd0;
                                    } else {
                                        ze1 = new ZE1();
                                    }
                                }
                            }
                        } else {
                            if (RD0.c) {
                                ze1 = new RD0();
                            } else {
                                ze1 = null;
                            }
                            if (ze1 == null) {
                                if (Integer.parseInt(System.getProperty("java.specification.version", "unknown")) < 9) {
                                    Class<?> cls2 = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
                                    qd0 = new QD0(cls2.getMethod("put", SSLSocket.class, Class.forName("org.eclipse.jetty.alpn.ALPN$Provider", true, null)), cls2.getMethod("get", SSLSocket.class), cls2.getMethod("remove", SSLSocket.class), Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider", true, null), Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider", true, null));
                                }
                                if (qd0 != null) {
                                    ze1 = qd0;
                                } else {
                                    ze1 = new ZE1();
                                }
                            }
                        }
                    }
                } else if ("OpenJSSE".equals(Security.getProviders()[0].getName())) {
                    if (RD0.c) {
                        ze1 = new RD0();
                    } else {
                        ze1 = null;
                    }
                    if (ze1 == null) {
                        if (Integer.parseInt(System.getProperty("java.specification.version", "unknown")) < 9) {
                            Class<?> cls3 = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
                            qd0 = new QD0(cls3.getMethod("put", SSLSocket.class, Class.forName("org.eclipse.jetty.alpn.ALPN$Provider", true, null)), cls3.getMethod("get", SSLSocket.class), cls3.getMethod("remove", SSLSocket.class), Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider", true, null), Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider", true, null));
                        }
                        if (qd0 != null) {
                            ze1 = qd0;
                        } else {
                            ze1 = new ZE1();
                        }
                    }
                } else {
                    if (C1847Rt1.d) {
                        ze1 = new C1847Rt1();
                    } else {
                        ze1 = null;
                    }
                    if (ze1 == null) {
                        if (RD0.c) {
                            ze1 = new RD0();
                        } else {
                            ze1 = null;
                        }
                        if (ze1 == null) {
                            if (Integer.parseInt(System.getProperty("java.specification.version", "unknown")) < 9) {
                                Class<?> cls4 = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
                                qd0 = new QD0(cls4.getMethod("put", SSLSocket.class, Class.forName("org.eclipse.jetty.alpn.ALPN$Provider", true, null)), cls4.getMethod("get", SSLSocket.class), cls4.getMethod("remove", SSLSocket.class), Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider", true, null), Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider", true, null));
                            }
                            if (qd0 != null) {
                                ze1 = qd0;
                            } else {
                                ze1 = new ZE1();
                            }
                        }
                    }
                }
            }
        } else if (!"BC".equals(Security.getProviders()[0].getName())) {
            if (C8560vr.d) {
                ze1 = new C8560vr();
            } else {
                ze1 = null;
            }
            if (ze1 == null) {
                if ("OpenJSSE".equals(Security.getProviders()[0].getName())) {
                    if (RD0.c) {
                        ze1 = new RD0();
                    } else {
                        ze1 = null;
                    }
                    if (ze1 == null) {
                        if (Integer.parseInt(System.getProperty("java.specification.version", "unknown")) < 9) {
                            Class<?> cls5 = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
                            qd0 = new QD0(cls5.getMethod("put", SSLSocket.class, Class.forName("org.eclipse.jetty.alpn.ALPN$Provider", true, null)), cls5.getMethod("get", SSLSocket.class), cls5.getMethod("remove", SSLSocket.class), Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider", true, null), Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider", true, null));
                        }
                        if (qd0 != null) {
                            ze1 = qd0;
                        } else {
                            ze1 = new ZE1();
                        }
                    }
                } else {
                    if (C1847Rt1.d) {
                        ze1 = new C1847Rt1();
                    } else {
                        ze1 = null;
                    }
                    if (ze1 == null) {
                        if (RD0.c) {
                            ze1 = new RD0();
                        } else {
                            ze1 = null;
                        }
                        if (ze1 == null) {
                            if (Integer.parseInt(System.getProperty("java.specification.version", "unknown")) < 9) {
                                Class<?> cls6 = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
                                qd0 = new QD0(cls6.getMethod("put", SSLSocket.class, Class.forName("org.eclipse.jetty.alpn.ALPN$Provider", true, null)), cls6.getMethod("get", SSLSocket.class), cls6.getMethod("remove", SSLSocket.class), Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider", true, null), Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider", true, null));
                            }
                            if (qd0 != null) {
                                ze1 = qd0;
                            } else {
                                ze1 = new ZE1();
                            }
                        }
                    }
                }
            }
        } else if ("OpenJSSE".equals(Security.getProviders()[0].getName())) {
            if (RD0.c) {
                ze1 = new RD0();
            } else {
                ze1 = null;
            }
            if (ze1 == null) {
                try {
                    if (Integer.parseInt(System.getProperty("java.specification.version", "unknown")) < 9) {
                        try {
                            Class<?> cls7 = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
                            qd0 = new QD0(cls7.getMethod("put", SSLSocket.class, Class.forName("org.eclipse.jetty.alpn.ALPN$Provider", true, null)), cls7.getMethod("get", SSLSocket.class), cls7.getMethod("remove", SSLSocket.class), Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider", true, null), Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider", true, null));
                        } catch (ClassNotFoundException | NoSuchMethodException unused) {
                        }
                    }
                } catch (NumberFormatException unused2) {
                }
                if (qd0 != null) {
                    ze1 = qd0;
                } else {
                    ze1 = new ZE1();
                }
            }
        } else {
            if (C1847Rt1.d) {
                ze1 = new C1847Rt1();
            } else {
                ze1 = null;
            }
            if (ze1 == null) {
                if (RD0.c) {
                    ze1 = new RD0();
                } else {
                    ze1 = null;
                }
                if (ze1 == null) {
                    if (Integer.parseInt(System.getProperty("java.specification.version", "unknown")) < 9) {
                        Class<?> cls8 = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
                        qd0 = new QD0(cls8.getMethod("put", SSLSocket.class, Class.forName("org.eclipse.jetty.alpn.ALPN$Provider", true, null)), cls8.getMethod("get", SSLSocket.class), cls8.getMethod("remove", SSLSocket.class), Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider", true, null), Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider", true, null));
                    }
                    if (qd0 != null) {
                        ze1 = qd0;
                    } else {
                        ze1 = new ZE1();
                    }
                }
            }
        }
        a = ze1;
        b = Logger.getLogger(C4273fq1.class.getName());
    }

    public static void i(int i, String str, Throwable th) {
        b.log(i == 5 ? Level.WARNING : Level.INFO, str, th);
    }

    public void a(SSLSocket sSLSocket) {
    }

    public Kg3 b(X509TrustManager x509TrustManager) {
        return new C6677op(c(x509TrustManager));
    }

    public InterfaceC8402vF2 c(X509TrustManager x509TrustManager) {
        X509Certificate[] acceptedIssuers = x509TrustManager.getAcceptedIssuers();
        return new C9088xp((X509Certificate[]) Arrays.copyOf(acceptedIssuers, acceptedIssuers.length));
    }

    public void d(SSLSocket sSLSocket, String str, List list) {
    }

    public void e(Socket socket, InetSocketAddress inetSocketAddress, int i) throws IOException {
        socket.connect(inetSocketAddress, i);
    }

    public String f(SSLSocket sSLSocket) {
        return null;
    }

    public Object g() {
        if (b.isLoggable(Level.FINE)) {
            return new Throwable("response.body().close()");
        }
        return null;
    }

    public boolean h(String str) {
        return true;
    }

    public void j(Object obj, String str) {
        if (obj == null) {
            str = str.concat(" To see where this was allocated, set the OkHttpClient logger level to FINE: Logger.getLogger(OkHttpClient.class.getName()).setLevel(Level.FINE);");
        }
        i(5, str, (Throwable) obj);
    }

    public SSLContext k() {
        return SSLContext.getInstance("TLS");
    }

    public SSLSocketFactory l(X509TrustManager x509TrustManager) {
        try {
            SSLContext sSLContextK = k();
            sSLContextK.init(null, new TrustManager[]{x509TrustManager}, null);
            return sSLContextK.getSocketFactory();
        } catch (GeneralSecurityException e) {
            throw new AssertionError("No System TLS: " + e, e);
        }
    }

    public X509TrustManager m() throws NoSuchAlgorithmException, KeyStoreException {
        TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
        trustManagerFactory.init((KeyStore) null);
        TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
        if (trustManagers.length == 1) {
            TrustManager trustManager = trustManagers[0];
            if (trustManager instanceof X509TrustManager) {
                return (X509TrustManager) trustManager;
            }
        }
        throw new IllegalStateException("Unexpected default trust managers: ".concat(Arrays.toString(trustManagers)).toString());
    }

    public final String toString() {
        return getClass().getSimpleName();
    }
}
