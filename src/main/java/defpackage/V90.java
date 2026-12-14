package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class V90 {
    public static final V90 O;
    public static final V90 P;
    public static final /* synthetic */ V90[] Q;
    public static final /* synthetic */ C5954m70 R;

    static {
        V90 v90 = new V90("STRAIGHT", 0);
        O = v90;
        V90 v91 = new V90("LEFT", 1);
        V90 v92 = new V90("RIGHT", 2);
        V90 v93 = new V90("UP", 3);
        V90 v94 = new V90("DOWN", 4);
        V90 v95 = new V90("DONE", 5);
        P = v95;
        V90[] v90Arr = {v90, v91, v92, v93, v94, v95};
        Q = v90Arr;
        R = new C5954m70(v90Arr);
    }

    public static V90 valueOf(String str) {
        return (V90) Enum.valueOf(V90.class, str);
    }

    public static V90[] values() {
        return (V90[]) Q.clone();
    }
}
