// ...existing code...
    @PostMapping("/create")
    public String createProduct(@Valid @ModelAttribute("product") Product product,
                                BindingResult result,
                                Model model,
                                RedirectAttributes ra) {
        // Kiểm tra category hợp lệ (phòng người dùng submit id rỗng / sai)
        if (product.getCategory() == null || product.getCategory().getCid() == null) {
            result.rejectValue("category.cid", "category.cid.required", "Phải chọn loại sản phẩm");
        } else {
            categoryRepo.findById(product.getCategory().getCid())
                    .ifPresentOrElse(product::setCategory,
                            () -> result.rejectValue("category.cid", "category.cid.invalid", "Loại sản phẩm không hợp lệ"));
        }

        if (result.hasErrors()) {
            model.addAttribute("categories", categoryRepo.findAll()); // phải nạp lại combobox khi có lỗi
            return "product/create";
        }

        productService.save(product);
        ra.addFlashAttribute("success", "Đã tạo sản phẩm mới thành công.");
        return "redirect:/products";
    }
// ...existing code...

