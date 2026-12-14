package defpackage;

import android.content.ComponentName;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Pc3 implements Handler.Callback {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ Pc3(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        switch (this.a) {
            case 0:
                int i = message.arg1;
                Qe3 qe3 = (Qe3) this.b;
                synchronized (qe3) {
                    try {
                        Sf3 sf3 = (Sf3) qe3.e.get(i);
                        if (sf3 == null) {
                            return true;
                        }
                        qe3.e.remove(i);
                        qe3.c();
                        Bundle data = message.getData();
                        if (data.getBoolean("unsupported", false)) {
                            sf3.c(new C0098Ay("Not supported by GmsCore", null));
                            return true;
                        }
                        sf3.a(data);
                        return true;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            default:
                int i2 = message.what;
                if (i2 != 0) {
                    if (i2 != 1) {
                        return false;
                    }
                    synchronized (((C6910pg3) this.b).a) {
                        try {
                            C5828le3 c5828le3 = (C5828le3) message.obj;
                            Le3 le3 = (Le3) ((C6910pg3) this.b).a.get(c5828le3);
                            if (le3 != null && le3.b == 3) {
                                String.valueOf(c5828le3);
                                new Exception();
                                ComponentName componentName = le3.f;
                                if (componentName == null) {
                                    c5828le3.getClass();
                                    componentName = null;
                                }
                                if (componentName == null) {
                                    String str = c5828le3.b;
                                    Je3.h(str);
                                    componentName = new ComponentName(str, "unknown");
                                }
                                le3.onServiceDisconnected(componentName);
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                        break;
                    }
                } else {
                    synchronized (((C6910pg3) this.b).a) {
                        try {
                            C5828le3 c5828le4 = (C5828le3) message.obj;
                            Le3 le4 = (Le3) ((C6910pg3) this.b).a.get(c5828le4);
                            if (le4 != null && le4.a.isEmpty()) {
                                if (le4.c) {
                                    le4.g.c.removeMessages(1, le4.e);
                                    C6910pg3 c6910pg3 = le4.g;
                                    c6910pg3.d.K(c6910pg3.b, le4);
                                    le4.c = false;
                                    le4.b = 2;
                                }
                                ((C6910pg3) this.b).a.remove(c5828le4);
                            }
                        } catch (Throwable th3) {
                            throw th3;
                        }
                        break;
                    }
                }
                return true;
        }
    }
}
