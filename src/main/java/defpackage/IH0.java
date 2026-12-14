package defpackage;

import java.net.InetSocketAddress;
import java.net.Socket;
import javax.net.SocketFactory;

/* JADX INFO: loaded from: classes.dex */
public final class IH0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public InterfaceC8620w42 S;
    public String T;
    public SocketFactory U;
    public int V;
    public int W;
    public int X;
    public final /* synthetic */ InterfaceC8620w42 Y;
    public final /* synthetic */ String Z;
    public final /* synthetic */ int a0;
    public final /* synthetic */ int b0;
    public final /* synthetic */ SocketFactory c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IH0(C9424z42 c9424z42, String str, int i, int i2, SocketFactory socketFactory, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.Y = c9424z42;
        this.Z = str;
        this.a0 = i;
        this.b0 = i2;
        this.c0 = socketFactory;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((IH0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new IH0((C9424z42) this.Y, this.Z, this.a0, this.b0, this.c0, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        String str;
        SocketFactory socketFactory;
        int i;
        int i2;
        InterfaceC8620w42 interfaceC8620w42;
        Socket socketCreateSocket;
        XU xu = XU.O;
        int i3 = this.X;
        if (i3 == 0) {
            Gg3.i(obj);
            InterfaceC8620w42 interfaceC8620w43 = this.Y;
            this.S = interfaceC8620w43;
            str = this.Z;
            this.T = str;
            SocketFactory socketFactory2 = this.c0;
            this.U = socketFactory2;
            int i4 = this.a0;
            this.V = i4;
            int i5 = this.b0;
            this.W = i5;
            this.X = 1;
            C9424z42 c9424z42 = (C9424z42) interfaceC8620w43;
            if (c9424z42.a(this) == xu) {
                return xu;
            }
            socketFactory = socketFactory2;
            i = i4;
            i2 = i5;
            interfaceC8620w42 = c9424z42;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i2 = this.W;
            i = this.V;
            socketFactory = this.U;
            str = this.T;
            interfaceC8620w42 = this.S;
            Gg3.i(obj);
        }
        if (socketFactory != null) {
            try {
                socketCreateSocket = socketFactory.createSocket();
            } catch (Exception unused) {
                str = null;
            } catch (Throwable th) {
                ((C9424z42) interfaceC8620w42).c();
                throw th;
            }
        } else {
            socketCreateSocket = null;
        }
        if (socketCreateSocket == null) {
            socketCreateSocket = new Socket();
        }
        try {
            socketCreateSocket.connect(new InetSocketAddress(str, i), i2);
            AbstractC8254uh3.a(socketCreateSocket, null);
            ((C9424z42) interfaceC8620w42).c();
            return str;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AbstractC8254uh3.a(socketCreateSocket, th2);
                throw th3;
            }
        }
    }
}
