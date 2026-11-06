package p263c6;

/* JADX INFO: renamed from: c6.n */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C4369n extends C4358c {
    C4369n() {
    }

    @Override // p263c6.C4358c
    /* JADX INFO: renamed from: c */
    int mo22815c(char c9, StringBuilder sb) {
        if (c9 == ' ') {
            sb.append((char) 3);
            return 1;
        }
        if (c9 >= '0' && c9 <= '9') {
            sb.append((char) (c9 - ','));
            return 1;
        }
        if (c9 >= 'a' && c9 <= 'z') {
            sb.append((char) (c9 - 'S'));
            return 1;
        }
        if (c9 < ' ') {
            sb.append((char) 0);
            sb.append(c9);
            return 2;
        }
        if (c9 <= '/') {
            sb.append((char) 1);
            sb.append((char) (c9 - '!'));
            return 2;
        }
        if (c9 <= '@') {
            sb.append((char) 1);
            sb.append((char) (c9 - '+'));
            return 2;
        }
        if (c9 >= '[' && c9 <= '_') {
            sb.append((char) 1);
            sb.append((char) (c9 - 'E'));
            return 2;
        }
        if (c9 == '`') {
            sb.append((char) 2);
            sb.append((char) 0);
            return 2;
        }
        if (c9 <= 'Z') {
            sb.append((char) 2);
            sb.append((char) (c9 - '@'));
            return 2;
        }
        if (c9 > 127) {
            sb.append("\u0001\u001e");
            return mo22815c((char) (c9 - 128), sb) + 2;
        }
        sb.append((char) 2);
        sb.append((char) (c9 - '`'));
        return 2;
    }

    @Override // p263c6.C4358c
    /* JADX INFO: renamed from: f */
    public int mo22817f() {
        return 2;
    }
}
