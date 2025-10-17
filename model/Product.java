// ...existing code...
    @NotNull(message="Phải chọn loại sản phẩm")
    @ManyToOne
    @JoinColumn(name = "id_loai_sp", nullable = false)
    private Category category;
// ...existing code...

