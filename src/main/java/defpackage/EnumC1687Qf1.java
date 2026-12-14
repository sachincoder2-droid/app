package defpackage;

/* JADX INFO: renamed from: Qf1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC1687Qf1 implements InterfaceC8965xM1 {
    /* JADX INFO: Fake field, exist only in values array */
    UNKNOWN_EVENT(0),
    MESSAGE_DELIVERED(1),
    /* JADX INFO: Fake field, exist only in values array */
    MESSAGE_OPEN(2);

    public final int O;

    EnumC1687Qf1(int i) {
        this.O = i;
    }

    @Override // defpackage.InterfaceC8965xM1
    public final int getNumber() {
        return this.O;
    }
}
