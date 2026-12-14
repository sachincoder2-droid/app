package defpackage;

/* JADX INFO: renamed from: fg3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC4232fg3 implements I43 {
    TYPE_UNKNOWN(0),
    TYPE_CONTACT_INFO(1),
    TYPE_EMAIL(2),
    TYPE_ISBN(3),
    TYPE_PHONE(4),
    TYPE_PRODUCT(5),
    TYPE_SMS(6),
    TYPE_TEXT(7),
    TYPE_URL(8),
    TYPE_WIFI(9),
    TYPE_GEO(10),
    TYPE_CALENDAR_EVENT(11),
    TYPE_DRIVER_LICENSE(12);

    public final int O;

    EnumC4232fg3(int i) {
        this.O = i;
    }

    @Override // defpackage.I43
    public final int a() {
        return this.O;
    }
}
