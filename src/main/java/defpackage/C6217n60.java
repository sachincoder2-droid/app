package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* JADX INFO: renamed from: n60, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C6217n60 implements InterfaceC3496cx {
    public final /* synthetic */ int O;
    public final /* synthetic */ C7288r60 P;

    public /* synthetic */ C6217n60(C7288r60 c7288r60, int i) {
        this.O = i;
        this.P = c7288r60;
    }

    @Override // defpackage.InterfaceC3496cx
    public final Object s(final C3229bx c3229bx) {
        switch (this.O) {
            case 0:
                final C7288r60 c7288r60 = this.P;
                final int i = 0;
                c7288r60.R.h.execute(new Runnable() { // from class: p60
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i) {
                            case 0:
                                c3229bx.b(c7288r60.P);
                                break;
                            default:
                                final C7288r60 c7288r61 = c7288r60;
                                EnumC1118Kt enumC1118Kt = c7288r61.P;
                                EnumC1118Kt enumC1118Kt2 = EnumC1118Kt.O;
                                C3229bx c3229bx2 = c3229bx;
                                if (enumC1118Kt == enumC1118Kt2) {
                                    C8360v60 c8360v60 = c7288r61.R;
                                    final InterfaceFutureC7364rO0 interfaceFutureC7364rO0A = c8360v60.a();
                                    Z03.i(true, interfaceFutureC7364rO0A, c3229bx2, AbstractC3162bg3.b());
                                    final int i2 = 0;
                                    c3229bx2.a(new Runnable() { // from class: q60
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            switch (i2) {
                                                case 0:
                                                    C7288r60 c7288r62 = c7288r61;
                                                    c7288r62.getClass();
                                                    InterfaceFutureC7364rO0 interfaceFutureC7364rO0 = interfaceFutureC7364rO0A;
                                                    if (!interfaceFutureC7364rO0.cancel(true)) {
                                                        Re3.f(null, interfaceFutureC7364rO0.isDone());
                                                        try {
                                                            ((JA0) interfaceFutureC7364rO0.get()).a();
                                                        } catch (InterruptedException | CancellationException | ExecutionException e) {
                                                            String str = c7288r62.R.a;
                                                            e.toString();
                                                            return;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    c7288r61.Q.remove(interfaceFutureC7364rO0A);
                                                    break;
                                            }
                                        }
                                    }, AbstractC3162bg3.b());
                                    c7288r61.Q.add(interfaceFutureC7364rO0A);
                                    final int i3 = 1;
                                    interfaceFutureC7364rO0A.a(new Runnable() { // from class: q60
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            switch (i3) {
                                                case 0:
                                                    C7288r60 c7288r62 = c7288r61;
                                                    c7288r62.getClass();
                                                    InterfaceFutureC7364rO0 interfaceFutureC7364rO0 = interfaceFutureC7364rO0A;
                                                    if (!interfaceFutureC7364rO0.cancel(true)) {
                                                        Re3.f(null, interfaceFutureC7364rO0.isDone());
                                                        try {
                                                            ((JA0) interfaceFutureC7364rO0.get()).a();
                                                        } catch (InterruptedException | CancellationException | ExecutionException e) {
                                                            String str = c7288r62.R.a;
                                                            e.toString();
                                                            return;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    c7288r61.Q.remove(interfaceFutureC7364rO0A);
                                                    break;
                                            }
                                        }
                                    }, c8360v60.h);
                                } else if (enumC1118Kt != EnumC1118Kt.P) {
                                    c3229bx2.c(new IllegalStateException("Unknown state: " + c7288r61.P));
                                } else {
                                    c3229bx2.c(new IllegalStateException("BufferProvider is not active."));
                                }
                                break;
                        }
                    }
                });
                return "fetchData";
            default:
                final C7288r60 c7288r61 = this.P;
                final int i2 = 1;
                c7288r61.R.h.execute(new Runnable() { // from class: p60
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i2) {
                            case 0:
                                c3229bx.b(c7288r61.P);
                                break;
                            default:
                                final C7288r60 c7288r62 = c7288r61;
                                EnumC1118Kt enumC1118Kt = c7288r62.P;
                                EnumC1118Kt enumC1118Kt2 = EnumC1118Kt.O;
                                C3229bx c3229bx2 = c3229bx;
                                if (enumC1118Kt == enumC1118Kt2) {
                                    C8360v60 c8360v60 = c7288r62.R;
                                    final InterfaceFutureC7364rO0 interfaceFutureC7364rO0A = c8360v60.a();
                                    Z03.i(true, interfaceFutureC7364rO0A, c3229bx2, AbstractC3162bg3.b());
                                    final int i3 = 0;
                                    c3229bx2.a(new Runnable() { // from class: q60
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            switch (i3) {
                                                case 0:
                                                    C7288r60 c7288r63 = c7288r62;
                                                    c7288r63.getClass();
                                                    InterfaceFutureC7364rO0 interfaceFutureC7364rO0 = interfaceFutureC7364rO0A;
                                                    if (!interfaceFutureC7364rO0.cancel(true)) {
                                                        Re3.f(null, interfaceFutureC7364rO0.isDone());
                                                        try {
                                                            ((JA0) interfaceFutureC7364rO0.get()).a();
                                                        } catch (InterruptedException | CancellationException | ExecutionException e) {
                                                            String str = c7288r63.R.a;
                                                            e.toString();
                                                            return;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    c7288r62.Q.remove(interfaceFutureC7364rO0A);
                                                    break;
                                            }
                                        }
                                    }, AbstractC3162bg3.b());
                                    c7288r62.Q.add(interfaceFutureC7364rO0A);
                                    final int i4 = 1;
                                    interfaceFutureC7364rO0A.a(new Runnable() { // from class: q60
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            switch (i4) {
                                                case 0:
                                                    C7288r60 c7288r63 = c7288r62;
                                                    c7288r63.getClass();
                                                    InterfaceFutureC7364rO0 interfaceFutureC7364rO0 = interfaceFutureC7364rO0A;
                                                    if (!interfaceFutureC7364rO0.cancel(true)) {
                                                        Re3.f(null, interfaceFutureC7364rO0.isDone());
                                                        try {
                                                            ((JA0) interfaceFutureC7364rO0.get()).a();
                                                        } catch (InterruptedException | CancellationException | ExecutionException e) {
                                                            String str = c7288r63.R.a;
                                                            e.toString();
                                                            return;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    c7288r62.Q.remove(interfaceFutureC7364rO0A);
                                                    break;
                                            }
                                        }
                                    }, c8360v60.h);
                                } else if (enumC1118Kt != EnumC1118Kt.P) {
                                    c3229bx2.c(new IllegalStateException("Unknown state: " + c7288r62.P));
                                } else {
                                    c3229bx2.c(new IllegalStateException("BufferProvider is not active."));
                                }
                                break;
                        }
                    }
                });
                return "acquireBuffer";
        }
    }
}
