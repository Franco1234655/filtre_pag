public List<Category> getAllCategories() {
    List<Category> list = new ArrayList<>();

    String sql = "SELECT id, name FROM product_category";
    try (Connection c = DBConnection.getDBConnection();
         PreparedStatement ps = c.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {

        while (rs.next()) {
            list.add(new Category(
                    rs.getInt("id"),
                    rs.getString("name")
            ));
        }

    } catch (Exception e) {
        e.printStackTrace();
    }
    return list;
}

